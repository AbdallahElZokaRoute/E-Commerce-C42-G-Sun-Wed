package com.route.e_commercec42gsunwed.screens.register

import androidx.compose.runtime.State
import com.route.domain.entities.auth.AuthResponseEntity

class RegisterContract {
    interface ViewModel {
        val states: State<States>
        val events: State<Events>
        fun doIntent(intent: Intents)
    }

    sealed interface States {
        data object Idle : States
        data object Loading : States
        data class Success(val authResponseEntity: AuthResponseEntity) : States
        data class Error(val errorMessage: String?) : States
    }

    sealed interface Events {
        data object Idle : Events
        data object ShowLoading : Events
        data class ShowErrorMessage(val errorMessage: String) : Events
        data object NavigateToHomeEvent : Events
    }

    sealed interface Intents {
        data object Idle : Intents
        data object RegisterClick : Intents
    }
}
