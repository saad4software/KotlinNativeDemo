package com.irsc.kotlinnativedemo.auth.ui.login

sealed interface LoginActions {
    class Login : LoginActions
    class RefreshToken : LoginActions

    data class OnUsernameUpdate(val username: String) : LoginActions
    data class OnPasswordUpdate(val password: String) : LoginActions

}