package com.route.e_commercec42gsunwed.screens.register

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity
import com.route.domain.usecases.RegisterUseCase
import com.route.e_commercec42gsunwed.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
) : ViewModel() {
    val emailState = mutableStateOf("")
    val emailErrorState = mutableStateOf<Int?>(null)
    val fullNameState = mutableStateOf("")
    val fullNameErrorState = mutableStateOf<Int?>(null)
    val passwordState = mutableStateOf("")
    val passwordErrorState = mutableStateOf<Int?>(null)
    val phoneNumberState = mutableStateOf("")
    val phoneNumberErrorState = mutableStateOf<Int?>(null)
    val state = mutableStateOf<Resource<AuthResponseEntity?>>(Resource.Initial())
    fun register() {
        if (validateFields()) {
            viewModelScope.launch {
                val response = registerUseCase.invoke(
                    RegisterRequestEntity(
                        passwordState.value,
                        phoneNumberState.value,
                        passwordState.value,
                        fullNameState.value,
                        emailState.value
                    )
                )
                response.collect {
                    state.value = it
                }
            }
        }
    }

    fun validateFields(): Boolean {
        val email = emailState.value.trim()
        val password = passwordState.value
        val fullName = fullNameState.value.trim()
        val phoneNumber = phoneNumberState.value.trim()
        if (fullName.isEmpty()) {
            fullNameErrorState.value = R.string.full_name_cant_be_empty
            return false
        } else {
            fullNameErrorState.value = null
        }
        if (phoneNumber.isEmpty()) {
            phoneNumberErrorState.value = R.string.phone_number_cant_be_empty
            return false
        } else phoneNumberErrorState.value = null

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
