package com.example.cartly

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.app.ui.theme.AppTheme
import com.example.cartly.presentation.navigation.AppNavigation
import dagger.hilt.android.AndroidEntryPoint

//create nav for all buttons in create account screen
//create nav for all buttons in login screen
//create configuration for registrationSuccessScreen
//state result create account screen
//http handling with snackbar create account screen
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme(
                darkTheme = false,
                content = { AppNavigation() }
            )
        }
    }
}

fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

