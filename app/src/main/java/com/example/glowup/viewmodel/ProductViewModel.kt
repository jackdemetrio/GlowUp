package com.example.glowup.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.glowup.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _uiState = MutableStateFlow(ProductUiState())

    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {

            _uiState.value = ProductUiState(isLoading = true)

            try {
                val products = repository.getProducts()

                _uiState.value = ProductUiState(
                    products = products
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _uiState.value = ProductUiState(
                    error = "Não foi possível carregar os produtos."
                )
            }
        }
    }
}