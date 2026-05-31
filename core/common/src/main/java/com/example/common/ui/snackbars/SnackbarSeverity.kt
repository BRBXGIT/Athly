package com.example.common.ui.snackbars

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class SnackbarSeverity {
    Info,
    Warning,
    Error,
    Critical;

    val containerColor: Color
        @Composable get() = when (this) {
            Info -> MaterialTheme.colorScheme.surfaceContainerHigh
            Warning -> MaterialTheme.colorScheme.tertiaryContainer
            Error -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.85f)
            Critical -> MaterialTheme.colorScheme.error
        }

    val contentColor: Color
        @Composable get() = when (this) {
            Info -> MaterialTheme.colorScheme.onSurface
            Warning -> MaterialTheme.colorScheme.onTertiaryContainer
            Error -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.85f)
            Critical -> MaterialTheme.colorScheme.onError
        }

    val actionColor: Color
        @Composable get() = MaterialTheme.colorScheme.primary
}