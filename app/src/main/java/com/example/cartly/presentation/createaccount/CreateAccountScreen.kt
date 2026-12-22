@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.cartly.presentation.createaccount

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.app.ui.theme.AppTheme
import com.example.app.ui.theme.SurfaceContainerHighestDark
import com.example.cartly.R
import com.example.cartly.presentation.core.InputField
import com.example.cartly.presentation.core.LabeledDivider
import com.example.cartly.presentation.core.StrengthPasswordLabel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//state result
//http handling with snackbar
//block screen with alpha unclicable if request has been sent
//blocking double click on the registartion button with correct state handling
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CreateAccountScreen(
    viewModel: CreateAccountViewModel,
    onNavigate: (CreateAccountNavEvent) -> Unit,
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    RootView(
        onTest = {viewModel.test()},
        onPersonalDataInputField = { viewModel.validatePersonalDataFields() },
        onPersonalDataChange = { viewModel.changeFirstNameAndLastName(it) },
        onEmailChange = { viewModel.validateEmail(it) },
        onEmailInputCheck = { viewModel.validateEmptyEmailField() },
        onPasswordRepeatableCheck = { viewModel.validateRepeatPassword(it) },
        onPasswordCheck = { viewModel.validatePassword(it) },
        onNavigate = onNavigate,
        uiState = uiState
    )
}

@Composable
private fun RootView(
    onTest: () -> Unit,
    onPasswordRepeatableCheck: (String) -> Unit,
    onPasswordCheck: (String) -> Unit,
    onEmailInputCheck: () -> Unit,
    onPersonalDataInputField: () -> Unit,
    onPersonalDataChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onNavigate: (CreateAccountNavEvent) -> Unit,
    uiState: CreateAccountState,
) {

    val scope = rememberCoroutineScope()

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Scaffold(
                topBar = {
                    CreateAccountTopBar(
                        modifier = Modifier,
                        onGoBack = { onNavigate(CreateAccountNavEvent.Back) })
                },
                content = { paddingValues ->
                    CreateAccountContentScreen(
                        uiState = uiState,
                        modifier = Modifier.padding(horizontal = 4.dp),
                        paddingValues = paddingValues,
                        onPersonalDataInputField = onPersonalDataInputField,
                        onPersonalDataChange = onPersonalDataChange,
                        onEmailChange = onEmailChange,
                        onEmailInputCheck = onEmailInputCheck,
                        onPasswordRepeatableCheck = onPasswordRepeatableCheck,
                        onPasswordCheck = onPasswordCheck,
                        onLoginClick = { onNavigate(CreateAccountNavEvent.Login) },
                        onBeginClick = {
                            scope.launch {
                                onTest.invoke()
                                delay(5000L)
                                onNavigate(CreateAccountNavEvent.Verify(email = uiState.emailData.email))
                            }
                        }
                    )
                },
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
            if (uiState.submissionStatus == SubmissionStatus.Loading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.5f))
                        .pointerInput(Unit) {
                            awaitPointerEventScope {
                                while (true) {
                                    awaitPointerEvent()
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
        }


}

@Composable
private fun CreateAccountContentScreen(
    onPasswordRepeatableCheck: (String) -> Unit,
    onPasswordCheck: (String) -> Unit,
    onEmailInputCheck: () -> Unit,
    onPersonalDataInputField: () -> Unit,
    onPersonalDataChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onBeginClick: (String) -> Unit,
    uiState: CreateAccountState,
    modifier: Modifier,
    paddingValues: PaddingValues
) {
    var isPasswordVisible by remember { mutableStateOf(false) }
    var isConfirmPasswordVisible by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    val hasBeenFocused = remember { mutableStateOf(false) }
    val emailInputTouched = remember { mutableStateOf(false) }
    val passwordInputTouched = remember { mutableStateOf(false) }
    val repeatPasswordInputTouched = remember { mutableStateOf(false) }

    LaunchedEffect(focusRequester) {
        hasBeenFocused.value = true
    }

    Column(
        modifier = modifier
            .imePadding()
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(36.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(
                    MaterialTheme.colorScheme.surface,
                    MaterialTheme.shapes.large
                )
                .clickable(
                    onClick = {},
                    enabled = true
                ),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                modifier = Modifier
                    .size(32.dp)
                    .padding(8.dp),
                painter = painterResource(R.drawable.google_icon),
                contentDescription = "Google Icon",
                tint = Color.Unspecified
            )
            Text(
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onBackground,
                text = "Zarejestruj się przez Google"
            )
        }

        Spacer(Modifier.height(24.dp))

        LabeledDivider(
            text = "LUB WYPEŁNIJ FORMULARZ",
            color = MaterialTheme.colorScheme.secondary,
            thickness = 1.dp
        )

        Spacer(Modifier.height(24.dp))

        InputField(
            modifier = Modifier
                .onFocusChanged { focusState ->
                    if (!focusState.isFocused && hasBeenFocused.value) {
                        onPersonalDataInputField()
                    }
                },
            value = uiState.personalData.rawInput,
            onValueChange = { value ->
                onPersonalDataChange(value)
            },
            label = "Imię i nazwisko",
            placeholder = "Jan Kowalski",
            leadingIcon = Icons.Outlined.Person,
            containerColor = MaterialTheme.colorScheme.surface,
            errorText = uiState.personalData.personalDataError,
            isError = uiState.personalData.isError,
            onNext = { focusManager.moveFocus(FocusDirection.Down) },
            imeAction = ImeAction.Next
        )

        Spacer(modifier = Modifier.height(24.dp))

        InputField(
            modifier = Modifier
                .onFocusChanged { focusState ->
                    if (focusState.hasFocus) {
                        emailInputTouched.value = true
                    }
                    if (emailInputTouched.value && !focusState.hasFocus) {
                        onEmailInputCheck()
                    }
                },
            value = uiState.emailData.rawInput,
            onValueChange = {
                if (emailInputTouched.value) {
                    onEmailChange(it)
                }
            },
            label = "Adres e-mail",
            placeholder = "jan@twojadomena.pl",
            leadingIcon = Icons.Outlined.Email,
            containerColor = MaterialTheme.colorScheme.surface,
            errorText = uiState.emailData.emailError,
            isError = uiState.emailData.isError,
            onNext = { focusManager.moveFocus(FocusDirection.Down) },
            imeAction = ImeAction.Next
        )

        Spacer(modifier = Modifier.height(24.dp))

        InputField(
            modifier = Modifier
                .onFocusChanged { focusState ->
                    if (focusState.hasFocus) {
                        passwordInputTouched.value = true
                    }
                    if (passwordInputTouched.value && !focusState.hasFocus) {
                        onPasswordCheck(uiState.passwordData.rawInput)
                    }
                },
            value = uiState.passwordData.rawInput,
            onValueChange = {
                onPasswordCheck(it)
            },
            label = "Hasło",
            placeholder = "Minimum 8 znaków",
            leadingIcon = Icons.Outlined.Lock,
            trailingIcon = if (isPasswordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
            onTrailingIconClick = { isPasswordVisible = !isPasswordVisible },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            containerColor = MaterialTheme.colorScheme.surface,
            errorText = uiState.passwordData.passwordError,
            isError = uiState.passwordData.isError,
            onNext = { focusManager.moveFocus(FocusDirection.Down) },
            imeAction = ImeAction.Next
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Siła hasła",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }

        StrengthPasswordLabel(
            modifier = Modifier.padding(vertical = 12.dp),
            strengthPassword = uiState.passwordData.passwordStrength
        )

        Text(
            fontSize = 14.sp,
            text = "Użyj min. 8 znaków,min. jednej wielkiej litery, cyfry i znaku specjalnego",
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )

        Spacer(modifier = Modifier.height(16.dp))

        InputField(
            modifier = Modifier.onFocusChanged { focusState ->
                if (focusState.hasFocus) {
                    repeatPasswordInputTouched.value = true
                }
                if (repeatPasswordInputTouched.value && !focusState.hasFocus) {
                    onPasswordRepeatableCheck(uiState.repeatPasswordData.repeatedPassword)
                }
            },
            value = uiState.repeatPasswordData.repeatedPassword,
            onValueChange = {
                onPasswordRepeatableCheck(it)
            },
            label = "Powtórz hasło",
            placeholder = "Powtórz hasło",
            leadingIcon = Icons.Outlined.Lock,
            trailingIcon = if (isConfirmPasswordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
            onTrailingIconClick = { isConfirmPasswordVisible = !isConfirmPasswordVisible },
            visualTransformation = if (isConfirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            containerColor = MaterialTheme.colorScheme.surface,
            errorText = uiState.repeatPasswordData.repeatedPasswordError,
            isError = uiState.repeatPasswordData.isError,
            onDone = { focusManager.clearFocus() },
            imeAction = ImeAction.Done
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(
                    if (uiState.isFormValid) MaterialTheme.colorScheme.primary else SurfaceContainerHighestDark,
                    MaterialTheme.shapes.large
                )
                .clickable(
                    onClick = {
                        onBeginClick(uiState.emailData.email)
                        // request and handle form submission
                        // wait for response
                        // if everything goes well display registration success screen
                    },
                    enabled = uiState.isFormValid && uiState.submissionStatus != SubmissionStatus.Loading
                ),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (uiState.submissionStatus != SubmissionStatus.Loading) {
                Text(
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.surface,
                    text = "Zarejestruj się i rozpocznij"
                )
                Icon(
                    modifier = Modifier
                        .size(24.dp)
                        .padding(4.dp),
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Zarejestruj się",
                    tint = MaterialTheme.colorScheme.surface
                )
            } else {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.surface
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                text = "Masz już konto?"
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                modifier = Modifier.clickable(
                    enabled = true,
                    onClick = {
                        onLoginClick()
                    }
                ),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                text = "Zaloguj się"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CreateAccountTopBar(
    modifier: Modifier,
    onGoBack: () -> Unit
) {
    TopAppBar(
        modifier = modifier.shadow(elevation = 4.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.shapes.extraSmall
                        ),
                    painter = painterResource(R.drawable.cartly_icon),
                    contentDescription = "Cartly Icon",
                )

                Text(
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    text = "Cartly"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        navigationIcon = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(
                    onClick = onGoBack,
                    content = {
                        Icon(
                            modifier = Modifier.size(32.dp),
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Wróć"
                        )
                    }
                )
            }
        },
        actions = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    text = "Create Account"
                )
                Surface(
                    modifier = Modifier.size(32.dp),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("AccountIcon"),
                        contentDescription = "Account Icon",
                    )
                }
            }
        }
    )
}

@Preview
@Composable
private fun CreateAccountScreenPreview() {
    AppTheme(
        content = {
            RootView(
                onPasswordRepeatableCheck = {},
                onPasswordCheck = {},
                onEmailInputCheck = {},
                onPersonalDataInputField = {},
                onPersonalDataChange = {},
                onEmailChange = {},
                onNavigate = {},
                onTest = {},
                uiState = CreateAccountState(submissionStatus = SubmissionStatus.Idle)
            )
        }
    )
}
