package com.irsc.kotlinnativedemo.auth.ui.login

import com.irsc.kotlinnativedemo.auth.domain.models.LoginResponse
import com.irsc.kotlinnativedemo.auth.domain.models.RefreshResponse
import com.irsc.kotlinnativedemo.auth.domain.models.UserModel

data class LoginState(
    val loginResponse: LoginResponse?,
    val userModel: UserModel?,
    val refreshResponse: RefreshResponse?,
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)