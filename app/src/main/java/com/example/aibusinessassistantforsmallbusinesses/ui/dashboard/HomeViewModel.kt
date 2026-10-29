package com.example.aibusinessassistantforsmallbusinesses.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.AppointmentEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn

data class HomeDashboardState(
    val monthlyRevenue: Double = 0.0,
    val monthlyExpenses: Double = 0.0,
    val outstandingInvoicesTotal: Double = 0.0,
    val overdueInvoicesCount: Int = 0,
    val netProfit: Double = 0.0,
    val lowStockCount: Int = 0,
    val todayAppointments: List<AppointmentEntity> = emptyList()
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val db = ParchxaDatabase.getDatabase(application)

    val dashboardState: StateFlow<HomeDashboardState> = combine(
        db.invoiceDao().getAllInvoices(),
        db.expenseDao().getAllExpenses(),
        db.productDao().getAllProducts(),
        db.appointmentDao().getAllAppointments()
    ) { invoices, expenses, products, appointments ->
        val revenue = invoices.sumOf { it.totalAmount }
        val expensesTotal = expenses.sumOf { it.amount }
        val outstandingInvoices = invoices.filter { it.status != InvoiceStatus.PAID }
        val outstandingTotal = outstandingInvoices.sumOf { it.totalAmount }
        val overdueCount = invoices.count { it.status == InvoiceStatus.OVERDUE }
        val lowStockCount = products.count { it.stockQuantity <= it.lowStockThreshold }

        HomeDashboardState(
            monthlyRevenue = revenue,
            monthlyExpenses = expensesTotal,
            outstandingInvoicesTotal = outstandingTotal,
            overdueInvoicesCount = overdueCount,
            netProfit = revenue - expensesTotal,
            lowStockCount = lowStockCount,
            todayAppointments = appointments
        )
    }
    .flowOn(Dispatchers.IO)
    .stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = HomeDashboardState()
    )
}
