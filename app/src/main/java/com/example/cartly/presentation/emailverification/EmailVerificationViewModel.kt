package com.example.cartly.presentation.emailverification

import androidx.compose.material3.SnackbarDuration
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartly.domain.usecase.ResendCodeUseCase
import com.example.cartly.domain.usecase.VerifyCodeUseCase
import com.example.cartly.data.network.NetworkResult
import com.example.cartly.presentation.core.Action
import com.example.cartly.presentation.core.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
internal class EmailVerificationViewModel @Inject constructor(
    private val verifyCodeUseCase: VerifyCodeUseCase,
    private val resendCodeUseCase: ResendCodeUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(EmailVerificationState("",""))
    val state = _state.asStateFlow()

    private val _event = MutableSharedFlow<Action>()
    val event = _event.asSharedFlow()

    internal fun changeCode(code: String) {
        _state.value = _state.value.copy(code = code)
    }

    internal fun verifyCode(){
        _state.update {
            it.copy(submissionResult = SubmissionResult.Loading)
        }
        if (isCorrectCode()) {
            viewModelScope.launch {
                val result = verifyCodeUseCase.invoke(_state.value.code)
                when(result) {
                    is NetworkResult.Success<*> -> {
                        _state.update {
                            it.copy(submissionResult = SubmissionResult.Success)
                        }
                    }
                    is NetworkResult.Error -> {
                        _state.update {
                            it.copy(submissionResult = SubmissionResult.Error("Verification failed"))
                        }
                        _event.emit(
                            Action.SnackbarEvent(
                                message = "Verifikacja nie powiodła się",
                                onDismiss = {},
                                actionLabel = "OK",
                                duration = SnackbarDuration.Short,
                                withDismissAction = true,
                                snackbarType = SnackbarType.Error
                            )
                        )
                    }
                }
            }
        }
    }

    internal fun resendCode(){
        viewModelScope.launch(Dispatchers.IO) {
            resendCodeUseCase.invoke()
        }
    }

    internal fun updateEmail(email:String){
        _state.update { currentState ->
            currentState.copy(email = email)
        }
    }

    private fun isCorrectCode(): Boolean {
        val code = _state.value.code
        return code.length == 6 && code.all { it.isDigit() }
    }
}
