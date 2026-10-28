package com.example.aibusinessassistantforsmallbusinesses.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.AppointmentDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.CustomerDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.ExpenseDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.InvoiceDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.ProductDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.dao.TaskDao
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.AppointmentEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.AppointmentStatus
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.CustomerEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.ExpenseEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceItemEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.InvoiceStatus
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.ProductEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.TaskEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.TaskPriority
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        CustomerEntity::class,
        InvoiceEntity::class,
        InvoiceItemEntity::class,
        ExpenseEntity::class,
        ProductEntity::class,
        AppointmentEntity::class,
        TaskEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ParchxaDatabase : RoomDatabase() {

    abstract fun customerDao(): CustomerDao
    abstract fun invoiceDao(): InvoiceDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun productDao(): ProductDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun taskDao(): TaskDao

    companion object {
        @Volatile
        private var INSTANCE: ParchxaDatabase? = null

        fun getDatabase(context: Context): ParchxaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ParchxaDatabase::class.java,
                    "parchxa_business_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database)
                    }
                }
            }

            suspend fun populateDatabase(db: ParchxaDatabase) {
                // Pre-populate sample customers
                val c1 = CustomerEntity("cust-101", "Sarah Jenkins", "Apex Design Studio", "sarah@apexdesign.com", "+1 (555) 234-5678", outstandingBalance = 450.0)
                val c2 = CustomerEntity("cust-102", "Michael Vance", "Vance Repairs LLC", "michael@vancerepairs.com", "+1 (555) 876-5432", outstandingBalance = 0.0)
                val c3 = CustomerEntity("cust-103", "Elena Rostova", "Beauty & Spa Salon", "elena@beautyspa.com", "+1 (555) 345-6789", outstandingBalance = 300.0)

                db.customerDao().insertCustomer(c1)
                db.customerDao().insertCustomer(c2)
                db.customerDao().insertCustomer(c3)

                // Pre-populate invoices
                val inv1 = InvoiceEntity("inv-101", "INV-101", "cust-101", "Sarah Jenkins", "2026-02-10", "2026-02-24", 450.0, 0.0, 0.0, 450.0, 0.0, InvoiceStatus.OVERDUE)
                val inv2 = InvoiceEntity("inv-102", "INV-102", "cust-103", "Elena Rostova", "2026-02-15", "2026-03-01", 300.0, 0.0, 0.0, 300.0, 0.0, InvoiceStatus.ISSUED)

                db.invoiceDao().insertInvoice(inv1)
                db.invoiceDao().insertInvoice(inv2)

                // Pre-populate expenses
                val exp1 = ExpenseEntity("exp-1", "Office Supplies & Paper", 120.0, "Office Supplies", "2026-02-12")
                val exp2 = ExpenseEntity("exp-2", "Software Subscriptions", 250.0, "Software", "2026-02-14")

                db.expenseDao().insertExpense(exp1)
                db.expenseDao().insertExpense(exp2)

                // Pre-populate products
                val p1 = ProductEntity("prod-1", "SKU-1001", "Premium Business Cards", "Custom printed cards", "Printing", 15.0, 35.0, 3, lowStockThreshold = 10)
                val p2 = ProductEntity("prod-2", "SKU-1002", "Wireless POS Scanner", "Barcode scanner", "Hardware", 80.0, 150.0, 12, lowStockThreshold = 5)

                db.productDao().insertProduct(p1)
                db.productDao().insertProduct(p2)

                // Pre-populate appointments
                val app1 = AppointmentEntity("app-1", "cust-101", "Sarah Jenkins", "Design Strategy Consultation", "2026-02-28", "10:00 AM", status = AppointmentStatus.SCHEDULED)

                db.appointmentDao().insertAppointment(app1)

                // Pre-populate tasks
                val task1 = TaskEntity("task-1", "Follow up with Sarah on Invoice #101", "Polite payment reminder for overdue balance", "2026-02-28", TaskPriority.HIGH)

                db.taskDao().insertTask(task1)
            }
        }
    }
}
