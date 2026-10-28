package com.example.aibusinessassistantforsmallbusinesses.ui.business.reports

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import com.example.aibusinessassistantforsmallbusinesses.util.FinancialCalculator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class FinancialReportData(
    val totalRevenue: Double = 0.0,
    val totalExpenses: Double = 0.0,
    val estimatedProfit: Double = 0.0,
    val outstandingReceivables: Double = 0.0,
    val paidInvoicesCount: Int = 0,
    val overdueInvoicesCount: Int = 0,
    val profitMarginPercent: Double = 0.0
)

class ReportsViewModel(application: Application) : AndroidViewModel(application) {

    val reportData: StateFlow<FinancialReportData>

    init {
        val db = ParchxaDatabase.getDatabase(application)
        val invoicesFlow = db.invoiceDao().getAllInvoices()
        val totalExpensesFlow = db.expenseDao().getTotalExpenses()

        reportData = combine(invoicesFlow, totalExpensesFlow) { invoices, expenses ->
            val revenue = invoices.sumOf { it.totalAmount }
            val exp = expenses ?: 0.0
            val profit = FinancialCalculator.calculateNetProfit(revenue, exp)
            val overdue = invoices.filter { it.status == InvoiceStatus.OVERDUE }
            val paid = invoices.filter { it.status == InvoiceStatus.PAID }
            val receivables = overdue.sumOf { it.totalAmount }
            val margin = if (revenue > 0) (profit / revenue) * 100 else 0.0

            FinancialReportData(
                totalRevenue = revenue,
                totalExpenses = exp,
                estimatedProfit = profit,
                outstandingReceivables = receivables,
                paidInvoicesCount = paid.size,
                overdueInvoicesCount = overdue.size,
                profitMarginPercent = Math.round(margin * 10.0) / 10.0
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = FinancialReportData()
        )
    }
}
