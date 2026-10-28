package com.example.aibusinessassistantforsmallbusinesses.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey val id: String,
    val description: String,
    val amount: Double,
    val category: String,
    val date: String,
    val currency: String = "USD",
    val paymentMethod: String = "Card",
    val customerId: String? = null,
    val receiptUri: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
