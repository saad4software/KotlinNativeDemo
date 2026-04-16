package com.irsc.kotlinnativedemo.auth.data

import com.irsc.kotlinnativedemo.auth.domain.AuthRepository
import com.irsc.kotlinnativedemo.auth.domain.models.LoginRequest
import com.irsc.kotlinnativedemo.auth.domain.models.LoginResponse
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshRequest
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshResponse
import com.irsc.kotlinnativedemo.auth.domain.models.UserModel
import com.irsc.kotlinnativedemo.core.data.safeCall
import com.irsc.kotlinnativedemo.core.domain.DataError
import com.irsc.kotlinnativedemo.core.domain.DataState
import com.irsc.kotlinnativedemo.core.domain.map
import com.irsc.kotlinnativedemo.core.domain.models.GenericResponse

class AuthRepositoryImpl(
    private val dataSource: AuthDataSource
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): DataState<LoginResponse, DataError.Remote> =
        safeCall<LoginResponse> {
            dataSource.authLogin(
                request = LoginRequest(
                    username = username,
                    password = password,
                    expiresInMins = 1,
                )
            )

        }.map { it }

    override suspend fun refreshToken(
        refreshToken: String
    ): DataState<RefreshResponse, DataError.Remote> =
        safeCall<RefreshResponse> {
            dataSource.authRefresh(
                request = RefreshRequest(
                    refreshToken = refreshToken,
                )
            )
        }


    override suspend fun getUser(
    ): DataState<UserModel, DataError.Remote> =
        safeCall<UserModel> {
            dataSource.authMe()
        }

}