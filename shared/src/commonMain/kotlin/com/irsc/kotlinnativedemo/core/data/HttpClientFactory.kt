package com.irsc.kotlinnativedemo.core.data

import com.irsc.kotlinnativedemo.auth.domain.models.RefreshRequest
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshResponse
import com.irsc.kotlinnativedemo.config.Constants.BASE_URL
import com.irsc.kotlinnativedemo.core.domain.DataStoreRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun create(engine: HttpClientEngine, dataStoreRepository: DataStoreRepository): HttpClient {
        return HttpClient(engine) {
            install(ContentNegotiation) {
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
            install(HttpTimeout) {
                socketTimeoutMillis = 20_000L
                requestTimeoutMillis = 20_000L
            }
            install(Auth) {
                bearer {
                    loadTokens {
                        val access = dataStoreRepository.getAccessToken()?.takeIf { it.isNotBlank() }
                            ?: return@loadTokens null
                        val refresh = dataStoreRepository.getRefreshToken().orEmpty()
                        BearerTokens(access, refresh)
                    }
                    refreshTokens {
                        val refreshToken = dataStoreRepository.getRefreshToken()
                            ?: return@refreshTokens null

                        val response: RefreshResponse = client.post("$BASE_URL/auth/refresh") {
                            markAsRefreshTokenRequest()
                            contentType(ContentType.Application.Json)
                            setBody(RefreshRequest(refreshToken = refreshToken))
                        }.body()

                        val newAccess = response.accessToken ?: return@refreshTokens null
                        val newRefresh = response.refreshToken ?: refreshToken

                        dataStoreRepository.saveAccessToken(newAccess)
                        dataStoreRepository.saveRefreshToken(newRefresh)

                        BearerTokens(newAccess, newRefresh)
                    }
                    sendWithoutRequest { request ->
                        val path = request.url.encodedPath
                        path != "/auth/login" && path != "/auth/refresh"
                    }
                    cacheTokens = false
                }
            }
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println(message)
                    }
                }
                level = LogLevel.ALL
            }
            defaultRequest {
                contentType(ContentType.Application.Json)
            }
        }
    }
}
