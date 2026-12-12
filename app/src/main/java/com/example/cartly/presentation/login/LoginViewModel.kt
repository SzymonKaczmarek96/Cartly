package com.example.cartly.presentation.login

import androidx.compose.material3.SnackbarDuration
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartly.domain.usecase.AuthorizeUseCase
import com.example.cartly.domain.usecase.LoginUseCase
import com.example.cartly.data.network.NetworkResult
import com.example.cartly.presentation.core.Action
import com.example.cartly.presentation.core.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val authorizeUseCase: AuthorizeUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    internal val state = _state.asStateFlow()

    private val _eventChannel = Channel<Action>(Channel.BUFFERED)
    internal val eventFlow = _eventChannel.receiveAsFlow()

    internal fun passwordChange(password: String) {
        if (password.length < 8) {
            updateState { currentState ->
                val passwordData = currentState.passwordData
                currentState.copy(
                    passwordData = passwordData.copy(
                        rawInput = password,
                        password = "",
                        isError = true,
                        errorMessage = "Hasło musi mieć co najmniej 8 znaków"
                    )
                )
            }
        } else {
            updateState { currentState ->
                val currentPasswordData = currentState.passwordData
                currentState.copy(
                    passwordData = currentPasswordData.copy(
                        rawInput = password,
                        password = password,
                        isError = false,
                        errorMessage = ""
                    )
                )
            }
        }
    }

    internal fun validateEmail(email: String) {
        val emailRegex = Regex(
            "^[A-Za-z0-9+._%\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}$"
        )
        if (emailRegex.matches(email.trim())) {
            updateState { currentState ->
                val emailData = currentState.emailData
                currentState.copy(
                    emailData = emailData.copy(
                        isError = false,
                        errorMessage = "",
                        rawInput = email,
                        email = email
                    )
                )
            }
        } else {
            updateState { currentState ->
                val emailData = currentState.emailData
                currentState.copy(
                    emailData = emailData.copy(
                        rawInput = email,
                        email = "",
                        isError = true,
                        errorMessage = "Nieprawidłowy format adresu e-mail"
                    )
                )
            }
        }
    }

   internal fun onLoginSubmitted() {
        updateState { currentState ->
            currentState.copy(
                submissionStatus = SubmissionStatus.Loading
            )
        }
        viewModelScope.launch(Dispatchers.IO) {
            val networkResult = loginUseCase(
                email = state.value.emailData.email,
                password = state.value.passwordData.password
            )
            when (networkResult) {
                is NetworkResult.Success<*> -> {
                    val authResult = authorizeUseCase.invoke()
                    if (authResult is NetworkResult.Success<*>) {
                        updateState { it.copy(submissionStatus = SubmissionStatus.Success) }
                        _eventChannel.send(
                            Action.SnackbarEvent(
                                message = "Zalogowano pomyślnie",
                                onDismiss = {},
                                actionLabel = "OK",
                                duration = SnackbarDuration.Short,
                                withDismissAction = true,
                                snackbarType = SnackbarType.Success
                            )
                        )
                    } else {
                        updateState { it.copy(submissionStatus = SubmissionStatus.Error("Błąd autoryzacji")) }
                        _eventChannel.send(
                            Action.SnackbarEvent(
                                message = "Email lub hasło jest nieprawidłowe",
                                onDismiss = {},
                                actionLabel = "OK",
                                duration = SnackbarDuration.Short,
                                withDismissAction = true,
                                snackbarType = SnackbarType.Error
                            )
                        )
                    }
                }
                is NetworkResult.Error -> {
                    updateState { it.copy(submissionStatus = SubmissionStatus.Error(networkResult.message)) }
                    _eventChannel.send(
                        Action.SnackbarEvent(
                            message = networkResult.message,
                            onDismiss = {},
                            actionLabel = "OK",
                            duration = SnackbarDuration.Short,
                            withDismissAction = true,
                            snackbarType = SnackbarType.Error
                        )
                    )
                }
                else -> {
                    updateState { it.copy(submissionStatus = SubmissionStatus.Error("Nieznany błąd")) }
                }
            }
        }
    }

    internal fun initSuccessVerification() {
        viewModelScope.launch(Dispatchers.Default) {
            _eventChannel.send(
                Action.SnackbarEvent(
                    message = "Verifikacja przebiegła pomyślnie",
                    onDismiss = {},
                    actionLabel = "OK",
                    duration = SnackbarDuration.Short,
                    withDismissAction = true,
                    snackbarType = SnackbarType.Success
                )
            )
        }
    }

    internal fun pickUpEmailAfterSuccessRegistration(email: String?){
        if (email == null) return
        _state.update { currentState ->
            val emailData = currentState.emailData
            currentState.copy(
                emailData = emailData.copy(
                    isError = false,
                    errorMessage = "",
                    rawInput = email,
                    email = email
                )
            )
        }
    }

    private fun updateState(transform: (LoginState) -> LoginState) {
        _state.update { currentState ->
            val newState = transform(currentState)
            newState.copy(
                isLoginEnabled = validateLoginScreenResource(newState)
            )
        }
    }

    private fun validateLoginScreenResource(state: LoginState): Boolean {
        val emailData = state.emailData
        val passwordData = state.passwordData
        return !emailData.isError
                && !passwordData.isError
                && emailData.email.isNotEmpty()
                && passwordData.password.isNotEmpty()
    }

    fun onEvent(event: LoginViewModelEvent) {
        when (event) {
            is LoginViewModelEvent.EmailChange -> {
                validateEmail(event.email)
            }
            is LoginViewModelEvent.PasswordChange -> {
                passwordChange(event.password)
            }
            is LoginViewModelEvent.LoginSubmitted -> {
                onLoginSubmitted()
            }
        }
    }
}

sealed interface LoginViewModelEvent {
    data class EmailChange(val email: String): LoginViewModelEvent
    data class PasswordChange(val password: String): LoginViewModelEvent
    data object LoginSubmitted : LoginViewModelEvent

}
