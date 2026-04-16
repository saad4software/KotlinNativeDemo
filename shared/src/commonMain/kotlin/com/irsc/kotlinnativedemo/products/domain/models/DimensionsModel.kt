package com.irsc.kotlinnativedemo.products.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DimensionsModel(
    @SerialName("depth")
    val depth: Double? = null,
    @SerialName("height")
    val height: Double? = null,
    @SerialName("width")
    val width: Double? = null
)