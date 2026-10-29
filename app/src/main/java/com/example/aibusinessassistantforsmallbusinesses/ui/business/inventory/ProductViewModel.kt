package com.example.aibusinessassistantforsmallbusinesses.ui.business.inventory

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.ProductEntity
import com.example.aibusinessassistantforsmallbusinesses.data.repository.ProductRepository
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
class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRepository

    val showLowStockOnly = MutableStateFlow(false)

    val products: StateFlow<List<ProductEntity>>

    init {
        val productDao = ParchxaDatabase.getDatabase(application).productDao()
        repository = ProductRepository(productDao)

        products = showLowStockOnly
            .flatMapLatest { lowOnly ->
                if (lowOnly) repository.lowStockProducts else repository.allProducts
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )
    }

    fun adjustStock(product: ProductEntity, delta: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val newQty = (product.stockQuantity + delta).coerceAtLeast(0)
            val updated = product.copy(stockQuantity = newQty)
            repository.updateProduct(updated)
        }
    }

    fun deleteProduct(product: ProductEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteProduct(product)
        }
    }

    fun addProduct(sku: String, name: String, costPrice: Double, sellingPrice: Double, quantity: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val product = ProductEntity(
                id = "prod-" + UUID.randomUUID().toString().take(8),
                sku = sku,
                name = name,
                costPrice = costPrice,
                sellingPrice = sellingPrice,
                stockQuantity = quantity
            )
            repository.insertProduct(product)
        }
    }
}
