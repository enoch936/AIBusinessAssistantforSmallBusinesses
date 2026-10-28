package com.example.aibusinessassistantforsmallbusinesses.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class AppointmentStatus {
    SCHEDULED, COMPLETED, CANCELLED
}

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val customerId: String,
    val customerName: String,
    val serviceName: String,
    val date: String,
    val time: String,
    val durationMinutes: Int = 30,
    val status: AppointmentStatus = AppointmentStatus.SCHEDULED,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
