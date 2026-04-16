package com.irsc.kotlinnativedemo.products.ui

import com.irsc.kotlinnativedemo.products.domain.models.ProductModel

data class ProductState (
    val productsList: List<ProductModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)