package com.example.cartly.presentation.registrationsuccess

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

internal data class RegistrationSuccessState(
    val code: String,
    val submissionResult: SubmissionResult = SubmissionResult.Loading
)

internal sealed interface SubmissionResult : Parcelable {
    @Parcelize
    data object Idle: SubmissionResult

    @Parcelize
    data object Loading: SubmissionResult

    @Parcelize
    data object Success: SubmissionResult

    @Parcelize
    data class Error(val message: String): SubmissionResult

}



