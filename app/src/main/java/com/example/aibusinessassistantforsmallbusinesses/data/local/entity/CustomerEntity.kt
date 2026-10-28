package com.example.aibusinessassistantforsmallbusinesses.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class CustomerEntity(
    @PrimaryKey val id: String,
    val name: String,
    val businessName: String = "",
    val email: String = "",
    val phone: String = "",
    val address: String = "",
    val category: String = "General",
    val notes: String = "",
    val outstandingBalance: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis()
)
