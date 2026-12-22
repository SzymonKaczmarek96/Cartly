package com.example.cartly.presentation.emailverification

sealed interface EmailVerificationNavEvent {
    data object Login : EmailVerificationNavEvent

    data class Verify(
        val email: String?, val isVerified: Boolean? = false
    ) : EmailVerificationNavEvent
}
