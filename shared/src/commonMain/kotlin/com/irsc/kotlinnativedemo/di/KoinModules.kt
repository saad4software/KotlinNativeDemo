package com.irsc.kotlinnativedemo.di


import com.irsc.kotlinnativedemo.auth.data.AuthDataSource
import com.irsc.kotlinnativedemo.auth.data.AuthRepositoryImpl
import com.irsc.kotlinnativedemo.auth.domain.AuthRepository
import com.irsc.kotlinnativedemo.auth.ui.login.LoginViewModel
import com.irsc.kotlinnativedemo.auth.ui.profile.ProfileViewModel
import com.irsc.kotlinnativedemo.core.data.DataStoreRepositoryImpl
import com.irsc.kotlinnativedemo.core.data.HttpClientFactory
import com.irsc.kotlinnativedemo.core.domain.DataStoreRepository
import com.irsc.kotlinnativedemo.home.presentation.HomeViewModel
import com.irsc.kotlinnativedemo.products.data.ProductDataSource
import com.irsc.kotlinnativedemo.products.data.ProductRepositoryImpl
import com.irsc.kotlinnativedemo.products.domain.ProductRepository
import com.irsc.kotlinnativedemo.products.ui.ProductViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.core.module.Module



val sharedModule = module {
    single { DataStoreProvider(get()) }
    singleOf(::DataStoreRepositoryImpl).bind<DataStoreRepository>()
    single { HttpClientFactory.create(get(), get()) }


    singleOf(::ProductDataSource)
    singleOf(::ProductRepositoryImpl).bind<ProductRepository>()

    viewModelOf(::ProductViewModel)


    singleOf(::AuthDataSource)
    singleOf(::AuthRepositoryImpl).bind<AuthRepository>()

    viewModelOf(::LoginViewModel)
    viewModelOf(::ProfileViewModel)



    viewModelOf(::HomeViewModel)
}

expect val platformModule: Module