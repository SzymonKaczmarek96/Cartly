package com.example.cartly.presentation.emailverification

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

internal data class EmailVerificationState(
    val code: String,
    val email: String,
    val submissionResult: SubmissionResult = SubmissionResult.Idle,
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
