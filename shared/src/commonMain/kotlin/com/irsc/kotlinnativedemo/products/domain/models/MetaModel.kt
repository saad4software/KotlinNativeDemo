package com.irsc.kotlinnativedemo.products.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MetaModel(
    @SerialName("barcode")
    val barcode: String? = null,
    @SerialName("createdAt")
    val createdAt: String? = null,
    @SerialName("qrCode")
    val qrCode: String? = null,
    @SerialName("updatedAt")
    val updatedAt: String? = null
)