package com.example.cartly.presentation.registrationsuccess

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object RegistrationSuccessDestination

fun NavGraphBuilder.registrationSuccessScreen(
    onGoToLoginClick: () -> Unit
){
    composable<RegistrationSuccessDestination> {
        RegistrationSuccessScreen(
            viewModel = hiltViewModel(),
            onGoToLoginClick = onGoToLoginClick
        )
    }
}

fun NavController.navigateToRegistrationSuccess() {
    navigate(RegistrationSuccessDestination){
        popUpTo(graph.id)
    }
}