package com.irsc.kotlinnativedemo.products.data

import com.irsc.kotlinnativedemo.core.data.safeCall
import com.irsc.kotlinnativedemo.core.domain.DataError
import com.irsc.kotlinnativedemo.core.domain.DataState
import com.irsc.kotlinnativedemo.core.domain.map
import com.irsc.kotlinnativedemo.core.domain.models.GenericResponse
import com.irsc.kotlinnativedemo.products.domain.ProductRepository
import com.irsc.kotlinnativedemo.products.domain.models.ProductModel
import com.irsc.kotlinnativedemo.products.domain.models.ProductResponse

class ProductRepositoryImpl(
    private val dataSource: ProductDataSource
) : ProductRepository {
    override suspend fun getProductsList(): DataState<List<ProductModel>, DataError.Remote> =
        safeCall<ProductResponse> {
            dataSource.productList()
        }.map { it.products ?: emptyList() }

    override suspend fun getProductsItem(id: Int): DataState<ProductModel, DataError.Remote> =
        safeCall<ProductModel> {
            dataSource.productGet(id=id)
        }
}