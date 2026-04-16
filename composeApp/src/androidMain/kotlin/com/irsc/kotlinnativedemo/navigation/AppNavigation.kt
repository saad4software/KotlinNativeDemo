package com.irsc.kotlinnativedemo.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.irsc.kotlinnativedemo.home.HomeScreen
import com.irsc.kotlinnativedemo.auth.LoginScreen
import com.irsc.kotlinnativedemo.profile.ProfileScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

//    val activity = LocalContext.current as ComponentActivity
//    val sharedCityViewModel: SharedCityViewModel = hiltViewModel(activity)

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBackNavigation = currentDestination?.route in listOf(AppRoutes.Profile)

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Kotlin Native Demo") },
                navigationIcon = {

                    if (showBackNavigation) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }

                }
            )
        },
        bottomBar = {

        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = AppRoutes.Login,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppRoutes.Home) {
                HomeScreen(
                    onProfile = {
                        navController.navigate(AppRoutes.Profile)
                    }
                )
            }
            composable(AppRoutes.Login) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(AppRoutes.Home) {
                            popUpTo(AppRoutes.Login) { inclusive = true }
                        }
                    }
                )
            }
            composable(AppRoutes.Profile) {
                ProfileScreen()
            }


        }
    }
}