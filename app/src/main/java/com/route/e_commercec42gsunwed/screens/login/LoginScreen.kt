package com.route.e_commercec42gsunwed.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.route.domain.base.Resource
import com.route.e_commercec42gsunwed.HomeDestination
import com.route.e_commercec42gsunwed.LocalNavController
import com.route.e_commercec42gsunwed.LoginDestination
import com.route.e_commercec42gsunwed.R
import com.route.e_commercec42gsunwed.RegistrationDestination
import com.route.e_commercec42gsunwed.SplashDestination
import com.route.e_commercec42gsunwed.screens.splash.SplashScreen
import com.route.e_commercec42gsunwed.utils.AuthButton
import com.route.e_commercec42gsunwed.utils.AuthTextField
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val scheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(scheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.route_logo), contentDescription = stringResource(
                R.string.login_screen_image
            ),
            modifier = Modifier.fillMaxWidth(0.6F), contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(86.dp))
        Text(
            stringResource(R.string.welcome_back_to_route),
            color = scheme.secondary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .align(Alignment.Start)

        )
        Text(
            stringResource(R.string.please_sign_in_with_your_mail),
            color = scheme.secondary,
            fontWeight = FontWeight.Light,

            fontSize = 18.sp,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .align(Alignment.Start)
        )
        Spacer(Modifier.height(40.dp))
        AuthTextField(
            state = viewModel.emailState, label = stringResource(R.string.email),
            hint = stringResource(
                R.string.enter_an_email
            ),
            error = viewModel.emailErrorState.value
        ) {}
        AuthTextField(
            state = viewModel.passwordState, label = stringResource(R.string.password),
            hint = stringResource(
                R.string.enter_an_password
            ),
            error = viewModel.passwordErrorState.value,
            isPassword = true
        ) {}
        AuthButton(
            text = stringResource(R.string.login),
            modifier = Modifier.padding(top = 60.dp, bottom = 12.dp)
        ) {
            viewModel.doIntent(LoginContract.Intents.LoginClicked)
        }
        Text(
            stringResource(R.string.don_t_have_an_account_create_account),
            color = scheme.secondary,
            fontWeight = FontWeight.Light,

            fontSize = 18.sp,
            modifier = Modifier.clickable(true) {
                viewModel.doIntent(LoginContract.Intents.RegisterClicked)
            }
        )
    }
    RenderStates(viewModel)
    TriggerEvent(viewModel)

}

@Composable
fun TriggerEvent(viewModel: LoginViewModel) {
    val navHostController = LocalNavController.current
    val event = viewModel.events.value
    when (event) {
        LoginContract.Events.Idle -> {}
        LoginContract.Events.NavigateToHome -> {
            LaunchedEffect(Unit) {
                navHostController.popBackStack(LoginDestination, true)
                delay(200)
                navHostController.navigate(HomeDestination)
            }
        }

        LoginContract.Events.NavigateToRegistration -> {
            LaunchedEffect(Unit) {
                navHostController.navigate(RegistrationDestination)
            }
        }

        LoginContract.Events.ShowLoading -> {
            ECommerceLoading()
        }
    }
}

@Composable
fun RenderStates(viewModel: LoginViewModel) {
    val state = viewModel.states.value
    when (state) {
        is LoginContract.States.Error -> {
            ECommerceAlertDialog(state.errorMessage)
        }

        LoginContract.States.Idle -> {}
        LoginContract.States.Loading -> {

        }

        is LoginContract.States.Success -> {}
    }
}

@Composable
fun ECommerceAlertDialog(errorMessage: String, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val dialogState = remember {
        mutableStateOf(true)
    }
    if (dialogState.value)
        AlertDialog(onDismissRequest = {
            dialogState.value = false
        }, confirmButton = {
            TextButton(onClick = { dialogState.value = false }) {
                Text(stringResource(R.string.ok))
            }
        }, text = {
            Text(errorMessage)
        })
}

@Composable
fun ECommerceLoading(modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    Dialog(onDismissRequest = {}) {
        Box(
            Modifier
                .size(100.dp)
                .background(Color.White, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator(color = scheme.primary)
        }
    }
}

@Preview
@Composable
private fun LoginScreenPreview() {
    LoginScreen()

}
