package com.irsc.kotlinnativedemo.auth.ui.profile

import com.irsc.kotlinnativedemo.auth.domain.models.UserModel

data class ProfileState(
    val profileResponse: UserModel?,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
