package com.route.e_commercec42gsunwed.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.route.domain.base.Resource
import com.route.e_commercec42gsunwed.HomeDestination
import com.route.e_commercec42gsunwed.LocalNavController
import com.route.e_commercec42gsunwed.LoginDestination
import com.route.e_commercec42gsunwed.R
import com.route.e_commercec42gsunwed.screens.login.ECommerceAlertDialog
import com.route.e_commercec42gsunwed.screens.login.ECommerceLoading
import com.route.e_commercec42gsunwed.utils.AuthButton
import com.route.e_commercec42gsunwed.utils.AuthTextField

//   1- Data Store  -> Key- Value pairs
//   2- Unit Testing ->

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = hiltViewModel(),
) {
    val scheme = MaterialTheme.colorScheme
//   Provider    Bloc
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
        Spacer(Modifier.height(40.dp))
        AuthTextField(
            state = viewModel.fullNameState, label = stringResource(R.string.full_name),
            hint = stringResource(
                R.string.enter_a_full_name
            ),
            error = viewModel.fullNameErrorState.value
        ) {}

        AuthTextField(
            state = viewModel.phoneNumberState, label = stringResource(R.string.phone_number),
            hint = stringResource(
                R.string.enter_your_phone_number
            ),
            error = viewModel.phoneNumberErrorState.value
        ) {}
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
            text = stringResource(R.string.register),
            modifier = Modifier.padding(top = 60.dp, bottom = 12.dp)
        ) {
            viewModel.doIntent(RegisterContract.Intents.RegisterClick)
        }
    }
    TriggerEvents(viewModel)
    RenderStates(viewModel)
}

@Composable
fun TriggerEvents(viewModel: RegisterViewModel) {
    val event = viewModel.events.value
    val navController = LocalNavController.current
    when (event) {
        RegisterContract.Events.Idle -> {}
        RegisterContract.Events.NavigateToHomeEvent -> {
            LaunchedEffect(Unit) {
                navController.popBackStack(LoginDestination, true)
                navController.navigate(HomeDestination)
            }
        }

        is RegisterContract.Events.ShowErrorMessage -> {
            ECommerceAlertDialog(event.errorMessage)
        }

        RegisterContract.Events.ShowLoading -> {
            ECommerceLoading()
        }
    }
}

@Composable
fun RenderStates(viewModel: RegisterViewModel) {
    val state = viewModel.states.value
    when (state) {
        is RegisterContract.States.Error -> {

        }

        RegisterContract.States.Idle -> {}
        RegisterContract.States.Loading -> {
            // Data Store
            // Unit Testing 
        }

        is RegisterContract.States.Success -> {

        }
    }
}

@Preview
@Composable
private fun RegisterScreenPreview() {
    RegisterScreen()

}
