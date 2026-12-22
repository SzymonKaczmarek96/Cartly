package com.example.cartly.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.cartly.findActivity
import com.example.cartly.presentation.createaccount.CreateAccountNavEvent
import com.example.cartly.presentation.createaccount.createAccountScreen
import com.example.cartly.presentation.createaccount.navigateToCreateAccountScreen
import com.example.cartly.presentation.emailverification.EmailVerificationNavEvent
import com.example.cartly.presentation.emailverification.emailVerificationScreen
import com.example.cartly.presentation.emailverification.navigateToEmailVerification
import com.example.cartly.presentation.login.LoginDestination
import com.example.cartly.presentation.login.LoginNavEvent
import com.example.cartly.presentation.login.loginScreen
import com.example.cartly.presentation.login.navigateToLoginScreen

@Composable
fun AppNavigation(){
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity()  }
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginDestination(),
    ) {

        loginScreen(
            onNavigate = { event ->
                when(event) {
                    LoginNavEvent.CloseApp -> activity?.finish()
                    LoginNavEvent.CreateAccount -> navController.navigateToCreateAccountScreen()
                    LoginNavEvent.Login -> {}
                }
            },
        )
        createAccountScreen(
            onNavigate = { event ->
                when(event) {
                    CreateAccountNavEvent.Back -> navController.popBackStack()
                    CreateAccountNavEvent.Login -> navController.popBackStack()
                    is CreateAccountNavEvent.Verify -> navController.navigateToEmailVerification(email = event.email)
                }
            },
        )
        emailVerificationScreen(
            onNavigate = { event ->
                when(event) {
                    EmailVerificationNavEvent.Login -> {}
                    is EmailVerificationNavEvent.Verify ->
                        navController.navigateToLoginScreen(
                            emailFromSuccessRegistration = event.email,
                            isVerified = event.isVerified ?: false
                        )

                }
            }
        )
    }

}