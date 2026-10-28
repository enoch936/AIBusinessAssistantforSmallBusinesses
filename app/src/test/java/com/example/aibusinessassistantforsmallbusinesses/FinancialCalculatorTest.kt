package com.example.aibusinessassistantforsmallbusinesses

import com.example.aibusinessassistantforsmallbusinesses.util.FinancialCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class FinancialCalculatorTest {

    @Test
    fun testSubtotalCalculation() {
        val items = listOf(
            Pair(2.0, 150.00),  // 300.00
            Pair(3.0, 49.99),   // 149.97
            Pair(1.0, 10.00)    // 10.00
        )
        val subtotal = FinancialCalculator.calculateSubtotal(items)
        assertEquals(459.97, subtotal, 0.001)
    }

    @Test
    fun testTaxAndTotalCalculation() {
        val subtotal = 100.00
        val tax = FinancialCalculator.calculateTax(subtotal, 8.5) // 8.50
        assertEquals(8.50, tax, 0.001)

        val total = FinancialCalculator.calculateTotal(subtotal, tax, discountAmount = 10.00) // 100 + 8.5 - 10 = 98.50
        assertEquals(98.50, total, 0.001)
    }

    @Test
    fun testOutstandingBalanceCalculation() {
        val total = 500.00
        val partialPayment = 200.00
        val balance = FinancialCalculator.calculateOutstandingBalance(total, partialPayment)
        assertEquals(300.00, balance, 0.001)

        val overpaidBalance = FinancialCalculator.calculateOutstandingBalance(total, 600.00)
        assertEquals(0.00, overpaidBalance, 0.001)
    }

    @Test
    fun testNetProfitCalculation() {
        val revenue = 12450.00
        val expenses = 4120.00
        val profit = FinancialCalculator.calculateNetProfit(revenue, expenses)
        assertEquals(8330.00, profit, 0.001)
    }
}
