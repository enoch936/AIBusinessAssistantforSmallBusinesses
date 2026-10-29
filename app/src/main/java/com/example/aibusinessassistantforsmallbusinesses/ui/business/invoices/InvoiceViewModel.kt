package com.example.aibusinessassistantforsmallbusinesses.ui.business.invoices

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceItemEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import com.example.aibusinessassistantforsmallbusinesses.data.repository.InvoiceRepository
import com.example.aibusinessassistantforsmallbusinesses.util.FinancialCalculator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class InvoiceViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InvoiceRepository

    val selectedStatusFilter = MutableStateFlow<InvoiceStatus?>(null)

    val invoices: StateFlow<List<InvoiceEntity>>

    init {
        val invoiceDao = ParchxaDatabase.getDatabase(application).invoiceDao()
        repository = InvoiceRepository(invoiceDao)

        invoices = selectedStatusFilter
            .flatMapLatest { status ->
                if (status == null) {
                    repository.allInvoices
                } else {
                    repository.getInvoicesByStatus(status)
                }
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )
    }

    fun markInvoiceAsPaid(invoice: InvoiceEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = invoice.copy(
                status = InvoiceStatus.PAID,
                amountPaid = invoice.totalAmount
            )
            repository.updateInvoice(updated)
        }
    }

    fun deleteInvoice(invoice: InvoiceEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteInvoice(invoice)
        }
    }

    fun createInvoice(
        customerName: String,
        issueDate: String,
        dueDate: String,
        items: List<Pair<String, Pair<Double, Double>>>,
        taxPercent: Double = 0.0,
        discountAmount: Double = 0.0
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val invoiceId = "inv-" + UUID.randomUUID().toString().take(8)
            val invoiceNumber = "INV-" + (100..999).random()

            val itemPairs = items.map { Pair(it.second.first, it.second.second) }
            val subtotal = FinancialCalculator.calculateSubtotal(itemPairs)
            val taxAmount = FinancialCalculator.calculateTax(subtotal, taxPercent)
            val totalAmount = FinancialCalculator.calculateTotal(subtotal, taxAmount, discountAmount)

            val invoiceEntity = InvoiceEntity(
                id = invoiceId,
                invoiceNumber = invoiceNumber,
                customerId = "cust-101",
                customerName = customerName,
                issueDate = issueDate,
                dueDate = dueDate,
                subtotal = subtotal,
                taxAmount = taxAmount,
                discountAmount = discountAmount,
                totalAmount = totalAmount,
                amountPaid = 0.0,
                status = InvoiceStatus.ISSUED
            )

            val invoiceItems = items.map { (desc, qtyPrice) ->
                InvoiceItemEntity(
                    id = UUID.randomUUID().toString(),
                    invoiceId = invoiceId,
                    description = desc,
                    quantity = qtyPrice.first,
                    unitPrice = qtyPrice.second,
                    total = qtyPrice.first * qtyPrice.second
                )
            }

            repository.insertInvoice(invoiceEntity, invoiceItems)
        }
    }
}
