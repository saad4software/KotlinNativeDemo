package com.irsc.kotlinnativedemo.auth.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    @SerialName("accessToken")
    val accessToken: String? = null,
    @SerialName("email")
    val email: String? = null,
    @SerialName("firstName")
    val firstName: String? = null,
    @SerialName("gender")
    val gender: String? = null,
    @SerialName("id")
    val id: Int? = null,
    @SerialName("image")
    val image: String? = null,
    @SerialName("lastName")
    val lastName: String? = null,
    @SerialName("refreshToken")
    val refreshToken: String? = null,
    @SerialName("username")
    val username: String? = null
)