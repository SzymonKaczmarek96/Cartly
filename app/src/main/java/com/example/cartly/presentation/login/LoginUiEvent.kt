package com.example.cartly.presentation.login

sealed interface LoginUiEvent {

    data object Login: LoginUiEvent
    data object CloseApp: LoginUiEvent
    data object CreateAccount: LoginUiEvent

}
