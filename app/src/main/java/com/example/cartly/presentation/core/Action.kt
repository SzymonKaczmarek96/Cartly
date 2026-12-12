package com.example.cartly.presentation.core

import androidx.compose.material3.SnackbarDuration

sealed interface Action {
    data class SnackbarEvent(
        val snackbarType: SnackbarType,
        val actionLabel: String,
        val onDismiss: () -> Unit,
        val withDismissAction: Boolean,
        val message: String,
        val duration: SnackbarDuration = SnackbarDuration.Short
    ): Action

}