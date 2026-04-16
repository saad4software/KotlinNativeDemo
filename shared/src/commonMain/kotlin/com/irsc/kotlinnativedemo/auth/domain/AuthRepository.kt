package com.irsc.kotlinnativedemo.auth.domain

import com.irsc.kotlinnativedemo.auth.domain.models.LoginResponse
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshResponse
import com.irsc.kotlinnativedemo.auth.domain.models.UserModel
import com.irsc.kotlinnativedemo.core.domain.DataError
import com.irsc.kotlinnativedemo.core.domain.DataState

interface AuthRepository {
    suspend fun login(username: String, password: String) : DataState<LoginResponse, DataError.Remote>
    suspend fun refreshToken(refreshToken: String) : DataState<RefreshResponse, DataError.Remote>
    suspend fun getUser() : DataState<UserModel, DataError.Remote>

}