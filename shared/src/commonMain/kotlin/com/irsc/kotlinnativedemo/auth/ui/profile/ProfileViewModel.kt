package com.irsc.kotlinnativedemo.auth.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.irsc.kotlinnativedemo.auth.domain.AuthRepository
import com.irsc.kotlinnativedemo.core.domain.DataStoreRepository
import com.irsc.kotlinnativedemo.core.domain.onError
import com.irsc.kotlinnativedemo.core.domain.onSuccess
import com.rickclephas.kmp.nativecoroutines.NativeCoroutinesState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: AuthRepository,
) : ViewModel() {
    private var profileJob: Job? = null

    private val _state = MutableStateFlow(ProfileState(
        profileResponse = null,
        isLoading = false,
        errorMessage = null,
    ))

    @NativeCoroutinesState
    val state: StateFlow<ProfileState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: ProfileActions) {
        when (action) {

            is ProfileActions.GetProfile -> {
                profileJob?.cancel()
                profileJob = getProfile()
            }

        }
    }

    private fun getProfile() = viewModelScope.launch {

        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .getUser().onSuccess { response ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        profileResponse = response
                    )
                }
            }
            .onError { error, message ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        profileResponse = null,
                        errorMessage = message ?: error.toString()
                    )
                }
            }
    }

}