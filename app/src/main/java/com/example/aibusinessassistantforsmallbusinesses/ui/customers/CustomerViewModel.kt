package com.example.aibusinessassistantforsmallbusinesses.ui.customers

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.CustomerEntity
import com.example.aibusinessassistantforsmallbusinesses.data.repository.CustomerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class CustomerViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CustomerRepository

    val searchQuery = MutableStateFlow("")

    val customers: StateFlow<List<CustomerEntity>>

    init {
        val database = ParchxaDatabase.getDatabase(application)
        repository = CustomerRepository(database.customerDao())

        customers = searchQuery
            .flatMapLatest { query ->
                repository.searchCustomers(query)
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )
    }

    fun deleteCustomer(customer: CustomerEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteCustomer(customer)
        }
    }

    fun addCustomer(
        name: String,
        businessName: String,
        email: String,
        phone: String,
        outstandingBalance: Double
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val customer = CustomerEntity(
                id = "cust-${UUID.randomUUID().toString().take(8)}",
                name = name,
                businessName = businessName,
                email = email,
                phone = phone,
                outstandingBalance = outstandingBalance
            )
            repository.insertCustomer(customer)
        }
    }
}
