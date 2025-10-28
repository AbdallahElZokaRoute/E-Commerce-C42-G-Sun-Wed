package com.route.e_commercec42gsunwed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.route.e_commercec42gsunwed.screens.login.LoginScreen
import com.route.e_commercec42gsunwed.screens.register.RegisterScreen
import com.route.e_commercec42gsunwed.screens.splash.SplashScreen
import com.route.e_commercec42gsunwed.ui.theme.ECommerceC42GSunWedTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // Activity / Fragment / Services
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ECommerceC42GSunWedTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding),
                        startDestination = SplashDestination
                    ) {
                        composable<SplashDestination>() {
                            SplashScreen(navController = navController)
                        }
                        composable<LoginDestination>() {
                            LoginScreen(navController = navController)
                        }
                        composable<RegistrationDestination>() {
                            RegisterScreen(navController = navController)
                        }
                        composable<HomeDestination> {

                        }

                    }
                }
            }
        }
    }
}
