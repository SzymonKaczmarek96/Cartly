package com.example.cartly.presentation.login

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

internal data class LoginState(
    val emailData: EmailData = EmailData(),
    val passwordData: PasswordData = PasswordData(),
    val submissionStatus: SubmissionStatus = SubmissionStatus.Idle,
    val isLoginEnabled: Boolean = false,
)

internal data class PasswordData(
    val rawInput: String = "",
    val password: String = "",
    val errorMessage: String = "",
    val isError: Boolean = false
)

internal data class EmailData(
    val rawInput: String = "",
    val email: String = "",
    val errorMessage: String = "",
    val isError: Boolean = false
)

internal sealed interface SubmissionStatus : Parcelable {
    @Parcelize
    data object Idle: SubmissionStatus

    @Parcelize
    data object Loading: SubmissionStatus

    @Parcelize
    data object Success: SubmissionStatus

    @Parcelize
    data class Error(val message: String): SubmissionStatus

}