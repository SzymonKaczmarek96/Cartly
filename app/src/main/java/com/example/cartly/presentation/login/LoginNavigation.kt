package com.example.cartly.presentation.login

import android.util.Log
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object LoginDestination

fun NavGraphBuilder.loginScreen(
    onCreateAccountClick: () -> Unit,
    onCloseApp: () -> Unit,
){

    composable<LoginDestination>{
        CreateLoginScreen(
            viewModel = hiltViewModel(),
            onCreateAccountClick = onCreateAccountClick,
            onCloseApp = onCloseApp
        )
    }
}

fun NavController.navigateToLoginScreen(){
    navigate(LoginDestination){
        popUpTo(graph.id)
    }
}