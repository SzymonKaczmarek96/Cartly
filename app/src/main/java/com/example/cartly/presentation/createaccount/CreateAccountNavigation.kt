package com.example.cartly.presentation.createaccount

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable


@Serializable
data object CreateAccountLoginDestination

fun NavGraphBuilder.createAccountScreen(
    onGoBack: () -> Unit,
    onLoginClick: () -> Unit,
    onBeginClick: (String) -> Unit
){
    composable<CreateAccountLoginDestination>{
        CreateAccountScreen(
            viewModel = hiltViewModel(),
            onGoBack = onGoBack,
            onLoginClick = onLoginClick,
            onBeginClick = onBeginClick
        )
    }
}

fun NavController.navigateToCreateAccountScreen(){
    navigate(CreateAccountLoginDestination){
    }
}