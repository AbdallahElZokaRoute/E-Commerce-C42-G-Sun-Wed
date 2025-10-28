package com.route.e_commercec42gsunwed.screens.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.usecases.LoginUseCase
import com.route.e_commercec42gsunwed.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
) : ViewModel() {
    val emailState = mutableStateOf("")
    val emailErrorState = mutableStateOf<Int?>(null)
    val passwordState = mutableStateOf("")
    val passwordErrorState = mutableStateOf<Int?>(null)
    val state = mutableStateOf<Resource<AuthResponseEntity?>>(Resource.Initial())
    fun login() {
        if (validateFields()) {
            // call the endpoint , Communicate with backend
            viewModelScope.launch {
                val response =
                    loginUseCase.invoke(LoginRequestEntity(passwordState.value, emailState.value))
                response.collect {
                    state.value = it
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
