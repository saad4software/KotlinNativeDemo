package com.irsc.kotlinnativedemo.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.irsc.kotlinnativedemo.auth.ui.login.LoginActions
import com.irsc.kotlinnativedemo.auth.ui.login.LoginViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit = {},
    viewModel: LoginViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsState()
    var validate by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(state.loginResponse?.accessToken) {
        if (state.loginResponse?.accessToken != null) {
            onLoginSuccess()
        }
    }


    Box {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .fillMaxSize()
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Logo",
            )
            Text(text = "Login")
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = state.username,
                onValueChange = {
                    viewModel.onAction(LoginActions.OnUsernameUpdate(it))
                },
                label = { Text("Username", color = Color.Gray) },
                isError = validate && state.username.isBlank(),
                supportingText = {
                    if (state.username.isBlank() && validate) Text("Username is required")
                },
                singleLine = true,
            )
            OutlinedTextField(
                value = state.password,
                onValueChange = {
                    viewModel.onAction(LoginActions.OnPasswordUpdate(it))
                },
                label = { Text("Password", color = Color.Gray) },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = validate && state.password.isBlank(),
                supportingText = {
                    if (state.password.isBlank() && validate) Text("Password is required")
                },

                singleLine = true,
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row() {
                Button(onClick = {
                    viewModel.onCancel()
                }) {
                    Text(text = "Cancel")
                }
                Spacer(modifier=Modifier.width(20.dp))
                Button(onClick = {
                    validate = true
                    if (state.username.isBlank()) {
                        Toast.makeText(context, "Username is required", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    if (state.password.isBlank()) {
                        Toast.makeText(context, "Password is required", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    viewModel.onAction(LoginActions.Login())
                }) {
                    Text(text = "Login")
                }

            }
        }
        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize()
                    .background(color = Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(80.dp),
                    strokeWidth = 8.dp
                )
            }
        }

    }

}

@Preview(showBackground = true)
@Composable
private fun PreviewLoginScreen() {
    LoginScreen()
}