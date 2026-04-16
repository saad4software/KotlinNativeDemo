package com.irsc.kotlinnativedemo.home.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.rickclephas.kmp.nativecoroutines.NativeCoroutinesState

class HomeViewModel : ViewModel() {
    private val _state = MutableStateFlow("initial state")

    @NativeCoroutinesState
    val state: StateFlow<String> = _state.asStateFlow()

    fun updateString(newString: String) {
        _state.value = newString
    }
}