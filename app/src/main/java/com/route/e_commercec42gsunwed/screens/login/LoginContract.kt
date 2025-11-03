package com.route.e_commercec42gsunwed.screens.login

import androidx.compose.runtime.State
import com.route.domain.entities.auth.AuthResponseEntity

class LoginContract {
    interface ViewModel {
        val states: State<States>
        val events: State<Events>
        fun doIntent(intent: Intents)
    }

    sealed interface Events {
        data object Idle : Events
        data object NavigateToRegistration : Events
        data object NavigateToHome : Events
        data object ShowLoading : Events
    }

    sealed interface States {
        data object Idle : States
        data object Loading : States
        data class Error(val errorMessage: String) : States
        data class Success(val authResponseEntity: AuthResponseEntity) : States
    }

    sealed interface Intents {
        data object Idle : Intents
        data object LoginClicked : Intents
        data object RegisterClicked : Intents
    }
}
