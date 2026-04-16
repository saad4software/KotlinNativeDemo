package com.irsc.kotlinnativedemo.auth.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    @SerialName("password")
    val password: String? = null,
    @SerialName("username")
    val username: String? = null,
    @SerialName("expiresInMins")
    val expiresInMins: Int? = null,
)