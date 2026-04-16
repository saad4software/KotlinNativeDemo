package com.irsc.kotlinnativedemo.auth.data

import com.irsc.kotlinnativedemo.auth.domain.models.LoginRequest
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshRequest
import com.irsc.kotlinnativedemo.config.Constants.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse

class AuthDataSource(
    private val httpClient: HttpClient
) {

    suspend fun authLogin(
        request: LoginRequest,
    ): HttpResponse {
        return httpClient.post (
            urlString = "$BASE_URL/auth/login"
        ) {
            setBody(request)
        }
    }

    suspend fun authRefresh(
        request: RefreshRequest,
    ): HttpResponse {
        return httpClient.post (
            urlString = "$BASE_URL/auth/refresh"
        ) {
            setBody(request)
        }
    }

    suspend fun authMe(): HttpResponse {
        return httpClient.get(
            urlString = "$BASE_URL/auth/me"
        )
    }



}