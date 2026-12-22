@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.cartly.presentation.login

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.rememberLifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import com.example.app.ui.theme.AppTheme
import com.example.app.ui.theme.SurfaceContainerHighestDark
import com.example.cartly.R
import com.example.cartly.presentation.core.Action
import com.example.cartly.presentation.core.CustomSnackbarLayout
import com.example.cartly.presentation.core.CustomSnackbarVisual
import com.example.cartly.presentation.core.InputField
import com.example.cartly.presentation.core.SnackbarType
import com.example.cartly.presentation.core.showCustomSnackbar
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest

@Composable
internal fun CreateLoginScreen(
    viewModel: LoginViewModel,
    onNavigate: (LoginNavEvent) -> Unit,
    emailFromSuccessRegistration: String?,
    isVerified: Boolean,
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.pickUpEmailAfterSuccessRegistration(emailFromSuccessRegistration)
        if(isVerified) {
            viewModel.initSuccessVerification()
        }
    }

    LoginScreen(
        uiState = uiState,
        onBackClick = { onNavigate.invoke(LoginNavEvent.CloseApp) },
        onEmailChange = { viewModel.onEvent(LoginViewModelEvent.EmailChange(it)) },
        onPasswordChange = { viewModel.onEvent(LoginViewModelEvent.PasswordChange(it)) },
        onLoginClick = { viewModel.onEvent(LoginViewModelEvent.LoginSubmitted) },
        onCreateAccountClick = { onNavigate.invoke(LoginNavEvent.CreateAccount) },
        eventFlow = viewModel.eventFlow,
    )
}

@Composable
private fun LoginScreen(
    uiState: LoginState,
    eventFlow: Flow<Action>,
    onBackClick: () -> Unit = {},
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onForgotPasswordClick: () -> Unit = {},
    onLoginClick: () -> Unit = {},
    onCreateAccountClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onPrivacyPolicyClick: () -> Unit = {},
) {
    var isPasswordVisible by remember { mutableStateOf(false) }
    val lifecycleOwner = rememberLifecycleOwner()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(eventFlow, lifecycleOwner) {
        eventFlow
            .flowWithLifecycle(
                lifecycle = lifecycleOwner.lifecycle,
                minActiveState = Lifecycle.State.STARTED
            )
            .collectLatest { event ->
                when (event) {
                    is Action.SnackbarEvent -> {
                        snackbarHostState.showCustomSnackbar(
                            message = event.message,
                            type = event.snackbarType,
                            duration = event.duration,
                            withDismissAction = event.withDismissAction
                        )
                    }
                }
            }
    }

    AnimatedContent(
        targetState = uiState.submissionStatus,
        content = { targetStatus ->
            when (targetStatus) {
                SubmissionStatus.Loading -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.secondaryContainer),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                else -> {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text(
                                        text = "Logowanie",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center
                                    )
                                },
                                navigationIcon = {
                                    IconButton(onClick = onBackClick) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Powrót"
                                        )
                                    }
                                },
                                actions = {
                                    Spacer(modifier = Modifier.width(48.dp))
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                                )
                            )
                        },
                        snackbarHost = {
                            SnackbarHost(
                                hostState = snackbarHostState,
                                snackbar = { snackbarData ->
                                    val customVisual = snackbarData.visuals as? CustomSnackbarVisual
                                    CustomSnackbarLayout(
                                        message = snackbarData.visuals.message,
                                        type = customVisual?.type ?: SnackbarType.Default,
                                        onDismiss = { snackbarData.dismiss() }
                                    )
                                }
                            )
                        },
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ) { paddingValues ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                                .imePadding()
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(contentAlignment = Alignment.TopEnd) {
                                    Box(
                                        modifier = Modifier
                                            .size(64.dp)
                                            .clip(RoundedCornerShape(18.dp))
                                            .background(MaterialTheme.colorScheme.surface),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.cartly_icon),
                                            contentDescription = "Cartly Logo",
                                            tint = Color.Unspecified,
                                            modifier = Modifier.size(40.dp)
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary)
                                            .border(
                                                2.dp,
                                                MaterialTheme.colorScheme.secondaryContainer,
                                                CircleShape
                                            )
                                    )
                                }

                                Text(
                                    text = "Witaj w Cartly",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onBackground
                                )

                                Text(
                                    text = "Współdzielone listy zakupów aktualizowane na żywo z Twoimi bliskimi.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    InputField(
                                        value = uiState.emailData.rawInput,
                                        onValueChange = onEmailChange,
                                        label = "E-mail",
                                        placeholder = "twoj.email@domena.pl",
                                        isError = uiState.emailData.isError,
                                        errorText = uiState.emailData.errorMessage,
                                        leadingIcon = Icons.Outlined.Email,
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                                    )

                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "Hasło",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onBackground
                                            )
                                            Text(
                                                text = "Nie pamiętasz hasła?",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.clickable { onForgotPasswordClick() }
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        InputField(
                                            value = uiState.passwordData.rawInput,
                                            onValueChange = onPasswordChange,
                                            label = "",
                                            placeholder = "••••••••••••",
                                            isError = uiState.passwordData.isError,
                                            errorText = uiState.passwordData.errorMessage,
                                            leadingIcon = Icons.Outlined.Lock,
                                            trailingIcon = if (isPasswordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                            onTrailingIconClick = {
                                                isPasswordVisible = !isPasswordVisible
                                            },
                                            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                                        )
                                    }

                                    Button(
                                        onClick = onLoginClick,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp),
                                        shape = CircleShape,
                                        enabled = uiState.isLoginEnabled,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.primary,
                                            contentColor = MaterialTheme.colorScheme.onPrimary,
                                            disabledContainerColor = SurfaceContainerHighestDark,
                                            disabledContentColor = MaterialTheme.colorScheme.surface
                                        )
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.Login,
                                            contentDescription = null,
                                            tint = if (uiState.isLoginEnabled) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.surface
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "Zaloguj się",
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (uiState.isLoginEnabled) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.surface,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                    }
                                }
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = "Nie masz jeszcze konta?",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )

                                    Text(
                                        text = "Dołącz do wspólnego planowania zakupów w kilka chwil.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center
                                    )

                                    OutlinedButton(
                                        onClick = onCreateAccountClick,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp),
                                        shape = CircleShape,
                                        border = BorderStroke(
                                            1.5.dp,
                                            MaterialTheme.colorScheme.primary
                                        ),
                                        colors = ButtonDefaults.outlinedButtonColors(
                                            containerColor = MaterialTheme.colorScheme.surface,
                                            contentColor = MaterialTheme.colorScheme.primary
                                        )
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.PersonAdd,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "Utwórz nowe konto",
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                    }
                                }
                            }

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(bottom = 16.dp, top = 8.dp)
                            ) {
                                val linkStyle = TextLinkStyles(
                                    style = SpanStyle(
                                        color = MaterialTheme.colorScheme.primary,
                                        textDecoration = TextDecoration.Underline,
                                        fontWeight = FontWeight.Medium
                                    )
                                )

                                val annotatedString = buildAnnotatedString {
                                    append("Kontynuując, akceptujesz ")
                                    pushLink(
                                        LinkAnnotation.Clickable(
                                            tag = "terms",
                                            styles = linkStyle,
                                            linkInteractionListener = { onTermsClick() }
                                        )
                                    )
                                    append("Regulamin Cartly")
                                    pop()
                                    append(" oraz ")
                                    pushLink(
                                        LinkAnnotation.Clickable(
                                            tag = "privacy",
                                            styles = linkStyle,
                                            linkInteractionListener = { onPrivacyPolicyClick() }
                                        )
                                    )
                                    append("Politykę Prywatności")
                                    pop()
                                    append(".")
                                }

                                Text(
                                    text = annotatedString,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        textAlign = TextAlign.Center
                                    ),
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    AppTheme {
        LoginScreen(
            uiState = LoginState(isLoginEnabled = true),
            onEmailChange = {},
            onPasswordChange = {},
            eventFlow = MutableSharedFlow(),
        )
    }
}
