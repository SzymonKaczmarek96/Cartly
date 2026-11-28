package com.example.cartly.presentation.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app.ui.theme.AppTheme

@Composable
fun CustomSnackbarLayout(
    message: String,
    type: SnackbarType,
    modifier: Modifier = Modifier,
    onDismiss: (() -> Unit)? = null
) {
    val color = type.getColor()
    val icon = when (type) {
        SnackbarType.Success -> Icons.Outlined.CheckCircle
        SnackbarType.Error -> Icons.Outlined.ErrorOutline
        SnackbarType.Default -> Icons.Outlined.Info
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(insets = WindowInsets.navigationBars)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        color = color.containerColor,
        contentColor = color.contentColor,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color.contentColor,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = color.contentColor,
                modifier = Modifier.weight(1f)
            )
            if (onDismiss != null) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Zamknij",
                        tint = color.contentColor
                    )
                }
            }
        }
    }
}

data class CustomSnackbarVisual(
    override val message: String,
    override val actionLabel: String? = null,
    override val duration: SnackbarDuration = SnackbarDuration.Short,
    override val withDismissAction: Boolean = false,
    val type: SnackbarType = SnackbarType.Default
) : SnackbarVisuals

suspend fun SnackbarHostState.showCustomSnackbar(
    message: String,
    actionLabel: String? = null,
    duration: SnackbarDuration = SnackbarDuration.Short,
    withDismissAction: Boolean = false,
    type: SnackbarType
): SnackbarResult {
    return showSnackbar(
        CustomSnackbarVisual(
            message = message,
            actionLabel = actionLabel,
            duration = duration,
            withDismissAction = withDismissAction,
            type = type
        )
    )
}

@Composable
fun SnackbarType.getColor(): SnackbarColor {
    return when (this) {
        is SnackbarType.Success -> SnackbarColor(
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )

        is SnackbarType.Default -> SnackbarColor(
            contentColor = MaterialTheme.colorScheme.onSurface,
            containerColor = MaterialTheme.colorScheme.surface
        )

        is SnackbarType.Error -> SnackbarColor(
            contentColor = MaterialTheme.colorScheme.onErrorContainer,
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    }
}

sealed interface SnackbarType {
    data object Default : SnackbarType
    data object Error : SnackbarType
    data object Success : SnackbarType
}

data class SnackbarColor(
    val contentColor: Color,
    val containerColor: Color
)

@Preview(showBackground = true)
@Composable
private fun CustomSnackbarLayoutsPreview() {
    AppTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CustomSnackbarLayout(
                message = "To jest informacja domyślna",
                type = SnackbarType.Default,
                onDismiss = {}
            )
            CustomSnackbarLayout(
                message = "Wystąpił błąd autoryzacji",
                type = SnackbarType.Error,
                onDismiss = {}
            )
            CustomSnackbarLayout(
                message = "Zalogowano pomyślnie!",
                type = SnackbarType.Success,
                onDismiss = {}
            )
        }
    }
}
