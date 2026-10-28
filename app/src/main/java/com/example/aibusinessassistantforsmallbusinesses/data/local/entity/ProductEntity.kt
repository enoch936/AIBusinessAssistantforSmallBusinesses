package com.example.aibusinessassistantforsmallbusinesses.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val sku: String,
    val name: String,
    val description: String = "",
    val category: String = "General",
    val costPrice: Double,
    val sellingPrice: Double,
    val stockQuantity: Int,
    val lowStockThreshold: Int = 5,
    val unit: String = "pcs",
    val currency: String = "USD",
    val createdAt: Long = System.currentTimeMillis()
)
