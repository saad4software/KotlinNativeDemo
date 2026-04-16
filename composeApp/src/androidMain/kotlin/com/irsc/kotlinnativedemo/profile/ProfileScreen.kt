package com.irsc.kotlinnativedemo.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.irsc.kotlinnativedemo.auth.ui.profile.ProfileActions
import com.irsc.kotlinnativedemo.auth.ui.profile.ProfileViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onAction(ProfileActions.GetProfile())
    }

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Text(text = "Profile Screen")
            Text(text = state.profileResponse?.username ?: "...")
            Text(text = state.profileResponse?.id.toString() ?: "...")
            Text(text = state.profileResponse?.email ?: "...")
            Text(text = state.profileResponse?.firstName ?: "...")
            Text(text = state.profileResponse?.lastName ?: "...")
            Text(text = state.profileResponse?.gender ?: "...")
            Text(text = state.profileResponse?.image ?: "...")

        }
    }
}