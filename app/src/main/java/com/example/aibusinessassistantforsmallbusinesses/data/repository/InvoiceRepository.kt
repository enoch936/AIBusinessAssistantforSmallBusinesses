package com.example.aibusinessassistantforsmallbusinesses.data.repository

import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.InvoiceDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceItemEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import kotlinx.coroutines.flow.Flow

class InvoiceRepository(private val invoiceDao: InvoiceDao) {
    val allInvoices: Flow<List<InvoiceEntity>> = invoiceDao.getAllInvoices()

    fun getInvoicesByStatus(status: InvoiceStatus): Flow<List<InvoiceEntity>> {
        return invoiceDao.getInvoicesByStatus(status)
    }

    suspend fun getInvoiceById(id: String): InvoiceEntity? {
        return invoiceDao.getInvoiceById(id)
    }

    suspend fun getInvoiceItems(invoiceId: String): List<InvoiceItemEntity> {
        return invoiceDao.getInvoiceItems(invoiceId)
    }

    suspend fun insertInvoice(invoice: InvoiceEntity, items: List<InvoiceItemEntity>) {
        invoiceDao.insertInvoice(invoice)
        if (items.isNotEmpty()) {
            invoiceDao.insertInvoiceItems(items)
        }
    }

    suspend fun updateInvoice(invoice: InvoiceEntity) {
        invoiceDao.updateInvoice(invoice)
    }

    suspend fun deleteInvoice(invoice: InvoiceEntity) {
        invoiceDao.deleteInvoice(invoice)
    }
}
