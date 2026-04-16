package com.irsc.kotlinnativedemo.core.domain

interface DataStoreRepository {

    suspend fun saveAccessToken(accessToken: String)
    suspend fun getAccessToken(): String?

    suspend fun saveRefreshToken(refreshToken: String)
    suspend fun getRefreshToken(): String?

}