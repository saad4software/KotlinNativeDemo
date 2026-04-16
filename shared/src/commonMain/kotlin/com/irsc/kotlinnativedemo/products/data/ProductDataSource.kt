package com.irsc.kotlinnativedemo.products.data

import com.irsc.kotlinnativedemo.config.Constants.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse

class ProductDataSource(
    private val httpClient: HttpClient
) {
    suspend fun productList(
        limit: Int = 10,
        skip: Int = 0,
        sortBy: String = "title",
        order: String = "asc",
    ): HttpResponse {
        return httpClient.get(
            urlString = "$BASE_URL/products/"
        ) {
            parameter("limit", limit)
            parameter("skip", skip)
            parameter("sortBy", sortBy)
            parameter("order", order)
        }
    }

    suspend fun productGet(
        id: Int,
    ): HttpResponse {
        return httpClient.get(
            urlString = "$BASE_URL/products/$id"
        )
    }
}