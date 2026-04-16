package com.irsc.kotlinnativedemo.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.irsc.kotlinnativedemo.core.data.createPreferencesDataStore
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single<DataStore<Preferences>> { createPreferencesDataStore(androidContext()) }
}