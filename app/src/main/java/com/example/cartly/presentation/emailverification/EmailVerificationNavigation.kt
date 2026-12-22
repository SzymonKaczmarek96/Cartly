package com.example.cartly.presentation.emailverification

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
data class EmailVerificationDestination(val email: String?)

fun NavGraphBuilder.emailVerificationScreen(
    onNavigate: (EmailVerificationNavEvent) -> Unit,
){
    composable<EmailVerificationDestination> { backStackEntry ->
        EmailVerificationScreen(
            viewModel = hiltViewModel(),
            email = backStackEntry.toRoute<EmailVerificationDestination>().email ?: "",
            onNavigate = onNavigate,
        )
    }
}

fun NavController.navigateToEmailVerification(email: String?) {
    navigate(EmailVerificationDestination(email)){
        popUpTo(graph.id)
    }
}
