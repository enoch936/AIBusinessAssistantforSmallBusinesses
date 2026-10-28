package com.example.aibusinessassistantforsmallbusinesses.util

import java.math.BigDecimal
import java.math.RoundingMode

object FinancialCalculator {

    fun calculateSubtotal(items: List<Pair<Double, Double>>): Double {
        return items.fold(BigDecimal.ZERO) { acc, (qty, price) ->
            acc.add(BigDecimal.valueOf(qty).multiply(BigDecimal.valueOf(price)))
        }.setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    fun calculateTax(subtotal: Double, taxRatePercent: Double): Double {
        val sub = BigDecimal.valueOf(subtotal)
        val rate = BigDecimal.valueOf(taxRatePercent).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)
        return sub.multiply(rate).setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    fun calculateTotal(subtotal: Double, taxAmount: Double, discountAmount: Double): Double {
        val sub = BigDecimal.valueOf(subtotal)
        val tax = BigDecimal.valueOf(taxAmount)
        val disc = BigDecimal.valueOf(discountAmount)
        return sub.add(tax).subtract(disc).setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    fun calculateOutstandingBalance(totalAmount: Double, amountPaid: Double): Double {
        val total = BigDecimal.valueOf(totalAmount)
        val paid = BigDecimal.valueOf(amountPaid)
        val balance = total.subtract(paid).setScale(2, RoundingMode.HALF_UP).toDouble()
        return if (balance < 0) 0.0 else balance
    }

    fun calculateNetProfit(revenue: Double, expenses: Double): Double {
        val rev = BigDecimal.valueOf(revenue)
        val exp = BigDecimal.valueOf(expenses)
        return rev.subtract(exp).setScale(2, RoundingMode.HALF_UP).toDouble()
    }
}
