package com.irsc.kotlinnativedemo.auth.ui.login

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

class LoginViewModel(
    private val repository: AuthRepository,
    private val dataStoreRepository: DataStoreRepository,
) : ViewModel() {

    private var loginJob: Job? = null
    private var refreshJob: Job? = null

    private val _state = MutableStateFlow(LoginState(
        loginResponse = null,
        userModel = null,
        refreshResponse = null,
        isLoading = false,
        errorMessage = null,
        username = "",
        password = ""
    ))

    @NativeCoroutinesState
    val state: StateFlow<LoginState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )


    fun onAction(action: LoginActions) {
        when (action) {
            is LoginActions.Login -> {
                loginJob?.cancel()
                loginJob = login(state.value.username, state.value.password)
            }

            is LoginActions.RefreshToken -> {
                refreshJob?.cancel()
                refreshJob = refreshToken()
            }

            is LoginActions.OnUsernameUpdate -> {
                _state.update {
                    it.copy(
                        username = action.username
                    )
                }
            }

            is LoginActions.OnPasswordUpdate -> {
                _state.update {
                    it.copy(
                        password = action.password
                    )
                }
            }

        }
    }

    fun onCancel() = viewModelScope.launch {
        _state.update {
            it.copy(
                errorMessage = dataStoreRepository.getAccessToken()
            )
        }
    }

    private fun login(username: String, password: String) = viewModelScope.launch {

        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .login(
                username = username,
                password = password
            ).onSuccess { response ->
                response.accessToken?.let { dataStoreRepository.saveAccessToken(it) }
                response.refreshToken?.let { dataStoreRepository.saveRefreshToken(it) }
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        loginResponse = response
                    )
                }
            }
            .onError { error, message ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        loginResponse = null,
                        errorMessage = message ?: error.toString()
                    )
                }
            }
    }

    private fun refreshToken() = viewModelScope.launch {

        _state.update {
            it.copy(
                isLoading = true
            )
        }
        repository
            .refreshToken(refreshToken = dataStoreRepository.getRefreshToken().orEmpty())
            .onSuccess { response ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        refreshResponse = response
                    )
                }
            }
            .onError { error, message ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        refreshResponse = null,
                        errorMessage = message ?: error.toString()
                    )
                }
            }
    }

}