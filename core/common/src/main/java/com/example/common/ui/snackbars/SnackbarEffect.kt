package com.example.common.ui.snackbars

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.material3.SnackbarDuration

data class SnackbarEffect(
    @param:StringRes val messageRes: Int,
    val severity: SnackbarSeverity,
    @param:StringRes val actionLabelRes: Int? = null,
    val action: (() -> Unit)? = null,
    val duration: SnackbarDuration = SnackbarDuration.Indefinite,
    val withDismissAction: Boolean = false,
) {
    fun toAthlySnackbar(context: Context) =
        AthlySnackbar(
            message = context.getString(this.messageRes),
            actionLabel = this.actionLabelRes?.let { res -> context.getString(res) },
            severity = this.severity,
            action = this.action,
            duration = this.duration,
            withDismissAction = this.withDismissAction,
        )
}
