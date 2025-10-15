package com.example.shoputil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoputil.navigation.AppScreen
import com.example.shoputil.ui.HomeScreen
import com.example.shoputil.ui.LoginScreen
import com.example.shoputil.ui.SplashScreen
import com.example.shoputil.ui.theme.ShopUtilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShopUtilTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf(AppScreen.Splash) }
    
    when (currentScreen) {
        AppScreen.Splash -> {
            SplashScreen(
                onTimeout = { currentScreen = AppScreen.Login }
            )
        }
        AppScreen.Login -> {
            LoginScreen(
                onLoginSuccess = { currentScreen = AppScreen.Home }
            )
        }
        AppScreen.Home -> {
            HomeScreen(
                onLogout = { currentScreen = AppScreen.Login }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
    ShopUtilTheme {
        AppNavigation()
    }
}