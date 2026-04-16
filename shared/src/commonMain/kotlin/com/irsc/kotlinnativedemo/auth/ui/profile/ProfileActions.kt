package com.irsc.kotlinnativedemo.auth.ui.profile

import com.irsc.kotlinnativedemo.auth.ui.login.LoginActions

sealed interface ProfileActions {
    class GetProfile : ProfileActions
}