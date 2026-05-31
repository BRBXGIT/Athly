package com.example.common.ui.snackbars

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.runtime.Immutable

@Immutable
interface AthlySnackbarConfig : SnackbarVisuals {
    override val message: String
    override val actionLabel: String?
    override val duration: SnackbarDuration
    override val withDismissAction: Boolean
    val severity: SnackbarSeverity
    val action: (() -> Unit)?
}