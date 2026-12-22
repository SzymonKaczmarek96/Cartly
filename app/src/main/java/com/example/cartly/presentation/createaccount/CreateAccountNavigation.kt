package com.example.cartly.presentation.createaccount

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object CreateAccountLoginDestination

fun NavGraphBuilder.createAccountScreen(
    onNavigate: (CreateAccountNavEvent) -> Unit = {},
){
    composable<CreateAccountLoginDestination>{
        CreateAccountScreen(
            viewModel = hiltViewModel(),
            onNavigate = onNavigate
        )
    }
}

fun NavController.navigateToCreateAccountScreen(){
    navigate(CreateAccountLoginDestination){
    }
}