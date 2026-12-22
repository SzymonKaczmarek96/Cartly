package com.example.cartly.presentation.createaccount

sealed interface CreateAccountNavEvent {
    data object Back: CreateAccountNavEvent
    data object Login: CreateAccountNavEvent
    data class Verify(val email: String) : CreateAccountNavEvent
}
