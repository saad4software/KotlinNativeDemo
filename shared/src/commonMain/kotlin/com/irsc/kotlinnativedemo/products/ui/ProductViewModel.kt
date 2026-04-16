package com.irsc.kotlinnativedemo.products.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.irsc.kotlinnativedemo.core.domain.onError
import com.irsc.kotlinnativedemo.core.domain.onSuccess
import com.irsc.kotlinnativedemo.products.domain.ProductRepository
import com.rickclephas.kmp.nativecoroutines.NativeCoroutinesState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private var productsJob: Job? = null

    private val _state = MutableStateFlow(
        ProductState(
            productsList = emptyList(),
            isLoading = false,
            errorMessage = null
        )
    )

    init {
        onAction(ProductAction.GetProductsList())
    }

    @NativeCoroutinesState
    val state: StateFlow<ProductState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )


    fun onAction(action: ProductAction) {
        when (action) {
            is ProductAction.GetProductsList -> {
                productsJob?.cancel()
                productsJob = getProductsList()
            }

            is ProductAction.GetProductsItem -> {
                TODO("Not yet implemented")
            }

            is ProductAction.GetProductsPage -> {
                TODO("Not yet implemented")
            }

        }

    }


    private fun getProductsList() = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }

        repository.getProductsList()
            .onSuccess { response ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        productsList = response
                    )
                }
            }
            .onError { error, message ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        productsList = emptyList(),
                        errorMessage = message ?: error.toString()
                    )
                }
            }
    }
}
