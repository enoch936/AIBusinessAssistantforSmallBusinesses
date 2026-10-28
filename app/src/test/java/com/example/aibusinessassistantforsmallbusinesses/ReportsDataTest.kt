package com.example.aibusinessassistantforsmallbusinesses

import com.example.aibusinessassistantforsmallbusinesses.ui.business.reports.FinancialReportData
import com.example.aibusinessassistantforsmallbusinesses.util.FinancialCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class ReportsDataTest {

    @Test
    fun testFinancialReportAggregation() {
        val totalRevenue = 15000.00
        val totalExpenses = 5000.00
        val netProfit = FinancialCalculator.calculateNetProfit(totalRevenue, totalExpenses)

        val profitMargin = if (totalRevenue > 0) (netProfit / totalRevenue) * 100 else 0.0

        val report = FinancialReportData(
            totalRevenue = totalRevenue,
            totalExpenses = totalExpenses,
            estimatedProfit = netProfit,
            outstandingReceivables = 1200.00,
            paidInvoicesCount = 8,
            overdueInvoicesCount = 2,
            profitMarginPercent = Math.round(profitMargin * 10.0) / 10.0
        )

        assertEquals(10000.00, report.estimatedProfit, 0.001)
        assertEquals(66.7, report.profitMarginPercent, 0.001)
        assertEquals(1200.00, report.outstandingReceivables, 0.001)
    }
}
