package com.irsc.kotlinnativedemo.di

import com.irsc.kotlinnativedemo.auth.ui.login.LoginViewModel
import com.irsc.kotlinnativedemo.auth.ui.profile.ProfileViewModel
import com.irsc.kotlinnativedemo.home.presentation.HomeViewModel
import com.irsc.kotlinnativedemo.products.ui.ProductViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.get


class KoinHelper : KoinComponent {
    fun productsViewModel() = get<ProductViewModel>()

    fun homeViewModel(): HomeViewModel = get()
    fun loginViewModel(): LoginViewModel = get()
    fun profileViewModel(): ProfileViewModel = get()
}