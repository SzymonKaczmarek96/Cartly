package com.example.cartly.presentation.login

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
data class LoginDestination(
    val email: String? = null,
    val isVerified: Boolean = false
)

fun NavGraphBuilder.loginScreen(
    onNavigate: (LoginNavEvent) -> Unit,
){
    composable<LoginDestination>{ backStackEntry ->
        CreateLoginScreen(
            viewModel = hiltViewModel(),
            onNavigate = onNavigate,
            emailFromSuccessRegistration = backStackEntry.toRoute<LoginDestination>().email,
            isVerified = backStackEntry.toRoute<LoginDestination>().isVerified
        )
    }
}

fun NavController.navigateToLoginScreen(emailFromSuccessRegistration: String?, isVerified: Boolean = false){
    navigate(LoginDestination(email = emailFromSuccessRegistration, isVerified = isVerified)){
        popUpTo(graph.id)
    }
}