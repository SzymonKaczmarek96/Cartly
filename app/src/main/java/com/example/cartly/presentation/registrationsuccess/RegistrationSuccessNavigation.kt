package com.example.cartly.presentation.registrationsuccess

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
data class RegistrationSuccessDestination(val email:String?)

fun NavGraphBuilder.registrationSuccessScreen(
    onGoToLoginClick: (String?, Boolean?) -> Unit
){
    composable<RegistrationSuccessDestination> { backStackEntry ->
        RegistrationSuccessScreen(
            viewModel = hiltViewModel(),
            onGoToLoginClick = { email, verified ->
                onGoToLoginClick(
                    email ?: backStackEntry.toRoute<RegistrationSuccessDestination>().email,
                    verified
                )
            }
        )
    }
}

fun NavController.navigateToRegistrationSuccess(email: String?) {
    navigate(RegistrationSuccessDestination(email)){
        popUpTo(graph.id)
    }
}