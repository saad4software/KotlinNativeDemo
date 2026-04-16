package com.irsc.kotlinnativedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.irsc.kotlinnativedemo.di.initKoin
import org.koin.android.ext.koin.androidContext
import com.irsc.kotlinnativedemo.navigation.AppNavigation
import com.irsc.kotlinnativedemo.product.ProductScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        initKoin {
            androidContext(applicationContext)
        }
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            AppNavigation()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}