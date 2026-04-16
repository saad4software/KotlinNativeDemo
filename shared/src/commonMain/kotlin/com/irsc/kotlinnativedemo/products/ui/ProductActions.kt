package com.irsc.kotlinnativedemo.products.ui


sealed interface ProductAction {

    class GetProductsList: ProductAction
    data class GetProductsItem(val id: Int): ProductAction
    data class GetProductsPage(val limit: Int, val skip: Int): ProductAction

}