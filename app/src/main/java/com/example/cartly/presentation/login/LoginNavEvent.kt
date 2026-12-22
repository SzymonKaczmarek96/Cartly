package com.example.cartly.presentation.login

sealed interface LoginNavEvent {

    data object Login: LoginNavEvent
    data object CloseApp: LoginNavEvent
    data object CreateAccount: LoginNavEvent

}
