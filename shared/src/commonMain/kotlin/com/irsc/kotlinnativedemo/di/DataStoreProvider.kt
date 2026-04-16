package com.irsc.kotlinnativedemo.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

class DataStoreProvider(
    val preferences: DataStore<Preferences>,
)