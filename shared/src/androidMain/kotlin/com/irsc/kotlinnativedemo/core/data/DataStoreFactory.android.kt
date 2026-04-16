package com.irsc.kotlinnativedemo.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

fun createPreferencesDataStore(context: Context): DataStore<Preferences> =
    createPreferencesDataStore(
        producePath = {
            context.filesDir.resolve(PREFERENCES_DATASTORE_FILE_NAME).absolutePath
        },
    )
