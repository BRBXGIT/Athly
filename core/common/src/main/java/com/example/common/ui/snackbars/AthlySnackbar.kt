package com.example.common.ui.snackbars

import androidx.compose.material3.SnackbarDuration
import androidx.compose.runtime.Immutable

@Immutable
data class AthlySnackbar(
    override val message: String,
    override val severity: SnackbarSeverity,
    override val actionLabel: String? = null,
    override val action: (() -> Unit)? = null,
    override val duration: SnackbarDuration = SnackbarDuration.Indefinite,
    override val withDismissAction: Boolean = false,
) : AthlySnackbarConfig