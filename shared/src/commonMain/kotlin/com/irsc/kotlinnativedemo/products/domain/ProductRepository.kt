package com.irsc.kotlinnativedemo.products.domain

import com.irsc.kotlinnativedemo.core.domain.DataError
import com.irsc.kotlinnativedemo.core.domain.DataState
import com.irsc.kotlinnativedemo.products.domain.models.ProductModel

interface ProductRepository {

    suspend fun getProductsList() : DataState<List<ProductModel>, DataError.Remote>
    suspend fun getProductsItem(id: Int) : DataState<ProductModel, DataError.Remote>
}