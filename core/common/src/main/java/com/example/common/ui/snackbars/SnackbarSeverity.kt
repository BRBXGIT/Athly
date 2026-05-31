package com.example.common.ui.snackbars

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
enum class SnackbarSeverity(
    val containerColor: Color,
    val contentColor: Color,
) {
    Info(
        containerColor = Color(0xFF1E2530),
        contentColor = Color(0xFFD2E4FF),
    ),
    Warning(
        containerColor = Color(0xFF2D2314),
        contentColor = Color(0xFFFFE09E),
    ),
    Error(
        containerColor = Color(0xFF2B1716),
        contentColor = Color(0xFFFFDAD6),
    ),
    Critical(
        containerColor = Color(0xFF1F0005),
        contentColor = Color(0xFFFFB3B3),
    );
}