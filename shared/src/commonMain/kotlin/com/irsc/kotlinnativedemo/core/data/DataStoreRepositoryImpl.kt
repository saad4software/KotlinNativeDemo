package com.irsc.kotlinnativedemo.core.data

import androidx.datastore.preferences.core.edit
import com.irsc.kotlinnativedemo.core.domain.DataStoreRepository
import com.irsc.kotlinnativedemo.di.DataStoreProvider
import kotlinx.coroutines.flow.first

class DataStoreRepositoryImpl(
    private val dataStore: DataStoreProvider
) : DataStoreRepository {

    override suspend fun saveAccessToken(accessToken: String) {
        dataStore.preferences.edit { prefs ->
            prefs[AuthPreferencesKeys.ACCESS_TOKEN] = accessToken
        }
    }

    override suspend fun getAccessToken(): String? =
        dataStore.preferences.data.first()[AuthPreferencesKeys.ACCESS_TOKEN]

    override suspend fun saveRefreshToken(refreshToken: String) {
        dataStore.preferences.edit { prefs ->
            prefs[AuthPreferencesKeys.REFRESH_TOKEN] = refreshToken
        }
    }

    override suspend fun getRefreshToken(): String? =
        dataStore.preferences.data.first()[AuthPreferencesKeys.REFRESH_TOKEN]

}