package com.irsc.kotlinnativedemo.core.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class ListResponse<T>(
    val count: Int,
    val next: String,
    val previous: String,
    val results: List<T>
)