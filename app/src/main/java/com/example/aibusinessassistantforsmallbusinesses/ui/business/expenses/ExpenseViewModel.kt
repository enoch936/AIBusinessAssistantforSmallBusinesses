package com.example.aibusinessassistantforsmallbusinesses.ui.business.expenses

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.ExpenseEntity
import com.example.aibusinessassistantforsmallbusinesses.data.repository.ExpenseRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ExpenseRepository

    val selectedCategoryFilter = MutableStateFlow<String?>(null)

    val expenses: StateFlow<List<ExpenseEntity>>
    val totalExpenses: StateFlow<Double?>

    init {
        val expenseDao = ParchxaDatabase.getDatabase(application).expenseDao()
        repository = ExpenseRepository(expenseDao)

        expenses = selectedCategoryFilter
            .flatMapLatest { cat ->
                if (cat == null) {
                    repository.allExpenses
                } else {
                    repository.allExpenses.map { list -> list.filter { it.category.equals(cat, ignoreCase = true) } }
                }
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )

        totalExpenses = repository.totalExpenses
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = 0.0
            )
    }

    fun addExpense(description: String, amount: Double, category: String, date: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val expense = ExpenseEntity(
                id = "exp-" + UUID.randomUUID().toString().take(8),
                description = description,
                amount = amount,
                category = category,
                date = date
            )
            repository.insertExpense(expense)
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteExpense(expense)
        }
    }
}
