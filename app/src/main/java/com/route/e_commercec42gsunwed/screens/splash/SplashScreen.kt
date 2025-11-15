package com.route.e_commercec42gsunwed.screens.splash

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.route.e_commercec42gsunwed.HomeDestination
import com.route.e_commercec42gsunwed.LocalNavController
import com.route.e_commercec42gsunwed.LoginDestination
import com.route.e_commercec42gsunwed.R
import com.route.e_commercec42gsunwed.SplashDestination
import com.route.e_commercec42gsunwed.ui.theme.whiteWith40Opacity
import kotlinx.coroutines.delay



@Composable
fun SplashScreen(modifier: Modifier = Modifier, viewModel: SplashViewModel = hiltViewModel()) {
    val backgroundColor = MaterialTheme.colorScheme.primary
    val navController = LocalNavController.current
    LaunchedEffect(Unit) {
        viewModel.navigate()
        delay(2_000) // 2_000 millis-> 2 Seconds
        Log.e("Splash", "SplashScreen: Splash 1")
        navController.popBackStack(SplashDestination, true)
        //  Paymob ->  Testing Environment ->
        //             Production Environment
        //
        //  Mini Q & A Session ( Today )
        //  Unit Testing Part 2 (8:00 PM Friday 14 / 11 / 2025  )
        //  Paymob (Payment Integration) + Adaptive UI (8:00 PM Tuesday 18 / 11 / 2025 )
        //  Q & A Session  & Feedbacks & Online Photo   ( 8:00 PM Friday 21 / 11 / 2025   )



        Log.e("Splash", "SplashScreen: Splash 2 After Pop Back Stack")
        delay(200)
        Log.e("Splash", "SplashScreen: Splash 3 After Delay")
        when (viewModel.navigationState.value) {
            SplashDirections.Login -> {
                navController.navigate(LoginDestination)
            }

            SplashDirections.Home -> {
                navController.navigate(HomeDestination)
            }

            null -> {
                viewModel.navigate()
            }
        }

        Log.e("Splash", "SplashScreen: Splash 4 After navigation")

        //        navController.popBackStack(SplashDestination, true)
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor),
        horizontalAlignment = Alignment.CenterHorizontally // Linear Layout (weightSum = 3)
    ) {
        // Call API Here  ....

        Box(
            modifier = Modifier
                .weight(1F)
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(whiteWith40Opacity, Color.Transparent)))
                .blur(150.dp),
        )
        Image(
            painter = painterResource(R.drawable.route_logo),
            contentDescription = stringResource(R.string.application_main_logo),
            modifier = Modifier
                .weight(1F)
                .fillMaxWidth(),
            contentScale = ContentScale.Fit,
        )
        Box(
            modifier = Modifier
                .weight(1F)
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Transparent, whiteWith40Opacity)))
                .blur(150.dp),
        )
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    SplashScreen()
}
