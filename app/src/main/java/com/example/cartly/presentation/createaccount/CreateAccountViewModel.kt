package com.example.cartly.presentation.createaccount

import android.os.Parcelable
import androidx.compose.material3.SnackbarDuration
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartly.data.network.NetworkResult
import com.example.cartly.domain.model.User
import com.example.cartly.domain.usecase.CreateAccountUseCase
import com.example.cartly.presentation.core.Action
import com.example.cartly.presentation.core.SnackbarType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize
import javax.inject.Inject

@HiltViewModel
internal class CreateAccountViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val createAccountPasswordValidation: CreateAccountPasswordValidation,
    private val createAccountUseCase: CreateAccountUseCase
) : ViewModel() {
    private val stateKey = "account_state"

    private val _createAccountEvent = Channel<Action>(Channel.BUFFERED)
    val createAccountEvent = _createAccountEvent.receiveAsFlow()

   internal val state = savedStateHandle.getStateFlow(
        key = stateKey,
        initialValue = CreateAccountState()
    )

    internal fun validatePersonalDataFields() {
        when {
            state.value.personalData.rawInput.isEmpty() -> {
                updatePersonalDataState(isError = true, errorMessage = "Imię i nazwisko jest wymagane")
            }
            state.value.personalData.rawInput.length < 4 -> {
                updatePersonalDataState(isError = true, errorMessage = "Imię i nazwisko jest za krótkie")
            }
            else -> {
                updatePersonalDataState(isError = false)
            }
        }
    }

   internal fun validateEmptyEmailField() {
        if (state.value.emailData.rawInput.isEmpty()) {
            updateEmailState(isError = true, errorMessage = "Adres e-mail jest wymagany")
        }
    }

   internal fun changeFirstNameAndLastName(personalData: String) {
        val trimmed = personalData.trim()
        val parts = trimmed.split("\\s+".toRegex(), limit = 3)

        val firstName = parts.getOrNull(0)?.lowercase() ?: ""
        val lastName = parts.getOrNull(1)?.lowercase() ?: ""

        updateState { currentState ->
            currentState.copy(
                personalData = currentState.personalData.copy(
                    rawInput = personalData,
                    firstName = firstName,
                    lastName = lastName
                )
            )
        }
    }

  internal fun validatePassword(password: String) {
        val passwordRegex = Regex(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?]).{8,}$"
        )
        when {
            password.length < 8 -> {
                updatePasswordStateWithError("Hasło jest za krótkie", password)
            }

            !passwordRegex.matches(password.trim()) -> {
                updatePasswordStateWithError("Hasło nie spełnia wymagań", password)
            }

            else -> {
                updatePasswordStateWithSuccess(password)
            }
        }
    }

 internal fun validateEmail(email: String) {
        val emailRegex = Regex(
            "^[A-Za-z0-9+._%\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}$"
        )
        if (emailRegex.matches(email.trim())) {
            updateEmailState(rawInput = email, email = email, isError = false)
        } else {
            updateEmailState(
                rawInput = email,
                isError = true,
                errorMessage = "Adres e-mail jest nieprawidłowy"
            )
        }
    }

    internal fun validateRepeatPassword(repeatPassword: String) {
        if (repeatPassword == state.value.passwordData.password && repeatPassword.isNotEmpty()) {
            updateRepeatPasswordState(
                repeatPassword = repeatPassword,
                passwordMatch = true,
                isError = false
            )
        } else {
            val errorMessage =
                if (repeatPassword.isEmpty()) "To pole nie może być puste" else "Hasła nie są identyczne"
            updateRepeatPasswordState(
                repeatPassword = repeatPassword,
                passwordMatch = false,
                isError = true,
                errorMessage = errorMessage
            )
        }
    }

    fun createUser(){
      val user = User(
          firstName = state.value.personalData.firstName,
          lastName = state.value.personalData.lastName,
          password = state.value.passwordData.password,
          email = state.value.emailData.email,
          favoriteItemIds = setOf()
      )
        viewModelScope.launch(Dispatchers.IO) {
            val result = createAccountUseCase.invoke(user)
            when(result){
                is NetworkResult.Error -> {
                    _createAccountEvent.send(
                        createErrorSnackbarEvent(result.message)
                    )
                }
                is NetworkResult.Success<*> -> Unit
            }
        }
    }

    fun test(){
    updateState {
        it.copy(submissionStatus = SubmissionStatus.Loading)
    }
    }

    private fun createErrorSnackbarEvent(message: String): Action {
        return Action.SnackbarEvent(
            message = message,
            onDismiss = {},
            actionLabel = "OK",
            duration = SnackbarDuration.Short,
            withDismissAction = true,
            snackbarType = SnackbarType.Error
        )
    }


    private fun checkIsFromValid(currentState: CreateAccountState): Boolean {
        return currentState.passwordData.passwordStrength != StrengthPassword.EmptyPassword
                && currentState.repeatPasswordData.passwordMatch
                && !currentState.emailData.isError
                && currentState.emailData.email.isNotEmpty()
                && currentState.personalData.rawInput.isNotEmpty()
                && currentState.personalData.rawInput.isNotBlank()
                && currentState.personalData.rawInput.length > 3
                && !currentState.passwordData.isError

    }

    private fun updatePersonalDataState(
        isError: Boolean,
        errorMessage: String = ""
    ) {
        updateState { currentState ->
            currentState.copy(
                personalData = currentState.personalData.copy(
                    isError = isError,
                    personalDataError = errorMessage
                )
            )
        }
    }

    private fun updateEmailState(
        rawInput: String? = null,
        email: String? = null,
        isError: Boolean,
        errorMessage: String = ""
    ) {
        updateState { currentState ->
            val currentEmailData = currentState.emailData
            currentState.copy(
                emailData = currentEmailData.copy(
                    rawInput = rawInput ?: currentEmailData.rawInput,
                    email = email ?: currentEmailData.email,
                    isError = isError,
                    emailError = errorMessage
                )
            )
        }
    }

    private fun updateRepeatPasswordState(
        repeatPassword: String,
        passwordMatch: Boolean,
        isError: Boolean,
        errorMessage: String = ""
    ) {
        updateState { currentState ->
            currentState.copy(
                repeatPasswordData = RepeatPasswordData(
                    repeatedPassword = repeatPassword,
                    passwordMatch = passwordMatch,
                    isError = isError,
                    repeatedPasswordError = errorMessage
                )
            )
        }
    }

    private fun updatePasswordStateWithError(
        errorMessage: String,
        password: String
    ) {
        val passwordData = state.value.passwordData
        updateState { currentState ->
            currentState.copy(
                passwordData = passwordData.copy(
                    rawInput = password,
                    password = password,
                    isError = true,
                    passwordError = errorMessage
                )
            )
        }
    }

    private fun updatePasswordStateWithSuccess(password: String) {
        val passwordStrength = createAccountPasswordValidation.validatePassword(password)
        val passwordData = state.value.passwordData
        updateState { currentState ->
            currentState.copy(
                passwordData = passwordData.copy(
                    rawInput = password,
                    isError = false,
                    passwordError = "",
                    password = password,
                    passwordStrength = passwordStrength
                )
            )
        }
    }

    private fun updateState(transform: (CreateAccountState) -> CreateAccountState) {
        val currentState = state.value
        val newState = transform(currentState)
        val finalState = newState.copy(
            isFormValid = checkIsFromValid(newState)
        )
        savedStateHandle[stateKey] = finalState
    }
}

@Parcelize
sealed class StrengthPassword : Parcelable {
    @Parcelize
    data object EmptyPassword : StrengthPassword()

    @Parcelize
    data object WeakPassword : StrengthPassword()

    @Parcelize
    data object MediumPassword : StrengthPassword()

    @Parcelize
    data object StrongPassword : StrengthPassword()

    @Parcelize
    data object VeryStrongPassword : StrengthPassword()
}