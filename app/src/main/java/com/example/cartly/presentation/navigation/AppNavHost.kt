package com.example.cartly.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.cartly.findActivity
import com.example.cartly.presentation.createaccount.createAccountScreen
import com.example.cartly.presentation.createaccount.navigateToCreateAccountScreen
import com.example.cartly.presentation.login.LoginDestination
import com.example.cartly.presentation.login.loginScreen
import com.example.cartly.presentation.login.navigateToLoginScreen
import com.example.cartly.presentation.registrationsuccess.navigateToRegistrationSuccess
import com.example.cartly.presentation.registrationsuccess.registrationSuccessScreen

@Composable
fun AppNavigation(){
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity()  }
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginDestination,
    ) {
        loginScreen(
            onCreateAccountClick = {
                navController.navigateToCreateAccountScreen()
            },
            onCloseApp = {
                activity?.finish()
            }
        )
        createAccountScreen(
            onGoBack = {
                navController.popBackStack()
            },
            onLoginClick = {
                navController.navigateToRegistrationSuccess()
            },
            onBeginClick = {
                navController.navigateToRegistrationSuccess()
            }
        )
        registrationSuccessScreen(
            onGoToLoginClick = {
                navController.navigateToLoginScreen()
            }
        )
    }

}