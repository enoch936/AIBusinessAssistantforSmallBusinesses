package com.example.aibusinessassistantforsmallbusinesses

import com.example.aibusinessassistantforsmallbusinesses.data.ai.ActionType
import com.example.aibusinessassistantforsmallbusinesses.data.ai.BusinessContextData
import com.example.aibusinessassistantforsmallbusinesses.data.ai.FirebaseAiServiceImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FirebaseAiServiceTest {

    private val service = FirebaseAiServiceImpl()

    @Test
    fun testOverduePromptWithOverdueInvoices() = runBlocking {
        val context = BusinessContextData(
            overdueInvoicesCount = 3,
            totalOverdueAmount = 950.0,
            lowStockCount = 0,
            monthlyRevenue = 12000.0,
            monthlyExpenses = 4000.0,
            pendingTasksCount = 1
        )

        val response = service.processUserPrompt("Which invoices are overdue?", context)

        assertTrue(response.replyText.contains("3 overdue invoices"))
        assertNotNull(response.proposedAction)
        assertEquals("Draft Payment Reminder", response.proposedAction?.title)
        assertEquals(ActionType.CREATE_PAYMENT_REMINDER, response.proposedAction?.actionType)
    }

    @Test
    fun testOverduePromptNoOverdueInvoices() = runBlocking {
        val context = BusinessContextData(
            overdueInvoicesCount = 0,
            totalOverdueAmount = 0.0,
            lowStockCount = 0,
            monthlyRevenue = 12000.0,
            monthlyExpenses = 4000.0,
            pendingTasksCount = 0
        )

        val response = service.processUserPrompt("Check overdue invoices", context)

        assertTrue(response.replyText.contains("no overdue invoices"))
        assertNull(response.proposedAction)
    }

    @Test
    fun testRevenueSummaryPrompt() = runBlocking {
        val context = BusinessContextData(
            overdueInvoicesCount = 0,
            totalOverdueAmount = 0.0,
            lowStockCount = 0,
            monthlyRevenue = 15000.0,
            monthlyExpenses = 5000.0,
            pendingTasksCount = 0
        )

        val response = service.processUserPrompt("Show sales summary", context)

        assertTrue(response.replyText.contains("15000.0"))
        assertTrue(response.replyText.contains("10000.0")) // Net profit: 15000 - 5000
    }
}
