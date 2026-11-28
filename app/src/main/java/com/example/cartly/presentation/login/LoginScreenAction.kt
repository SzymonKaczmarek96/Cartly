package com.example.cartly.presentation.login

import android.util.Log
import androidx.compose.material3.SnackbarDuration
import com.example.cartly.presentation.core.SnackbarType


//TODO wait for refactor
sealed interface LoginScreenAction {

    data class SnackbarEvent(
        val snackbarType: SnackbarType,
        val actionLabel: String,
        val onDismiss: () -> Unit,
        val withDismissAction: Boolean,
        val message: String,
        val duration: SnackbarDuration = SnackbarDuration.Short
    ): LoginScreenAction

}