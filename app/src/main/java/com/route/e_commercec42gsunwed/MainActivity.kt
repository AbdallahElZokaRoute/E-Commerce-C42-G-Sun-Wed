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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.route.e_commercec42gsunwed.screens.login.LoginScreen
import com.route.e_commercec42gsunwed.screens.register.RegisterScreen
import com.route.e_commercec42gsunwed.screens.splash.SplashScreen
import com.route.e_commercec42gsunwed.ui.theme.ECommerceC42GSunWedTheme
import dagger.hilt.android.AndroidEntryPoint

val LocalNavController = compositionLocalOf<NavHostController> {
    error("There's no Nav Controller")
}

enum class ShoppingCardViewType {
    COLUMN,
    ROW
}


//     UI repeats itself <-> Reusablility
//     Logic Repeats it self <->   BaseViewModel
//                                 compositionLocalOf   <->
//

// MVVM ->    Screens -> LoginScreen <->  LoginViewModel
//                                         Reusablitity

@AndroidEntryPoint // Activity / Fragment / Services
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            ECommerceC42GSunWedTheme {
                val navController = rememberNavController()
                // Theme , User Object , Localization
                CompositionLocalProvider(LocalNavController provides navController) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        NavHost(
                            navController = navController,
                            modifier = Modifier.padding(innerPadding),
                            startDestination = SplashDestination
                        ) {
                            composable<SplashDestination> {
                                SplashScreen()
                            }
                            composable<LoginDestination> {
                                LoginScreen()
                            }
                            composable<RegistrationDestination> {
                                RegisterScreen()
                            }
                            composable<HomeDestination> {

                            }

                        }
                    }

                }
            }
        }
    }
}
