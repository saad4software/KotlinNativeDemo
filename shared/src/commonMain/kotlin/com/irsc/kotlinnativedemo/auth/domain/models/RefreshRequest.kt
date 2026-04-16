package com.irsc.kotlinnativedemo.auth.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RefreshRequest(
    @SerialName("refreshToken")
    val refreshToken: String? = null
)