package com.route.e_commercec42gsunwed.screens.splash

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.route.domain.usecases.localStorage.GetTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getTokenUseCase: GetTokenUseCase,
) : ViewModel() {
    val navigationState = mutableStateOf<SplashDirections?>(null)
    fun navigate() {
        viewModelScope.launch {
            val token = getTokenUseCase.invoke()
            if (token.isEmpty()) {
                navigationState.value = SplashDirections.Login
            } else {
                navigationState.value = SplashDirections.Home
            }
        }
    }
}

enum class SplashDirections {
    Login,
    Home
}
