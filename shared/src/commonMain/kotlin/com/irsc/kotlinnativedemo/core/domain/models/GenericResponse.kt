package com.irsc.kotlinnativedemo.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class GenericResponse<T>(
    val code: Int,
    val data: T?,
    val message: String?,
    val status: String
)