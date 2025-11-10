package com.route.e_commercec42gsunwed.screens.login

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.base.Resource
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.usecases.auth.LoginUseCase
import com.route.domain.usecases.localStorage.SetTokenUseCase
import com.route.e_commercec42gsunwed.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val setTokenUseCase: SetTokenUseCase,
) : ViewModel(), LoginContract.ViewModel {
    val emailState = mutableStateOf("")
    val emailErrorState = mutableStateOf<Int?>(null)
    val passwordState = mutableStateOf("")
    val passwordErrorState = mutableStateOf<Int?>(null)
    private val _states: MutableState<LoginContract.States> =
        mutableStateOf(LoginContract.States.Idle)
    override val states: State<LoginContract.States>
        get() = _states

    private val _events: MutableState<LoginContract.Events> =
        mutableStateOf(LoginContract.Events.Idle)//  Events.NavigateToRegister
    override val events: State<LoginContract.Events>
        get() = _events

    override fun doIntent(intent: LoginContract.Intents) {
        when (intent) {
            LoginContract.Intents.Idle -> {}
            LoginContract.Intents.LoginClicked -> {
                login()
            }

            LoginContract.Intents.RegisterClicked -> {
                _events.value = LoginContract.Events.NavigateToRegistration
                viewModelScope.launch {
                    delay(1_000)
                    _events.value = LoginContract.Events.Idle
                }
            }
        }
    }

    fun login() {
        if (validateFields()) {
            // call the endpoint , Communicate with backend
            viewModelScope.launch {
                val response =
                    loginUseCase.invoke(LoginRequestEntity(passwordState.value, emailState.value))
                response.collect {
                    when (it) {
                        is Resource.Error -> {
                            _events.value = LoginContract.Events.Idle
                            _states.value = LoginContract.States.Error(it.errorMessage)
                        }

                        is Resource.Initial -> {

                        }

                        is Resource.Loading -> {
                            _states.value =
                                LoginContract.States.Loading //  Loading (Presentation Layer) X Data Layer
                            _events.value = LoginContract.Events.ShowLoading
                        }

                        is Resource.Success -> {
                            _events.value = LoginContract.Events.Idle
                            if (it.data != null) {
                                _states.value = LoginContract.States.Success(it.data!!)
                                setTokenUseCase.invoke(it.data?.token ?: "")
                                _events.value = LoginContract.Events.NavigateToHome
                            }
                        }
                    }
                }
            }
        }
    }

    fun validateFields(): Boolean {
        val email = emailState.value.trim()
        val password = passwordState.value
        if (email.isEmpty()) {
            emailErrorState.value = R.string.email_cant_be_empty
            return false
        } else {
            emailErrorState.value = null
        }
        if (email.isBlank()) {
            emailErrorState.value = R.string.email_cant_be_blank
            return false
        } else {
            emailErrorState.value = null
        }
        if (password.isEmpty()) {
            passwordErrorState.value = R.string.password_cant_be_empty
            return false
        } else {
            passwordErrorState.value = null
        }
        return true
    }


}
