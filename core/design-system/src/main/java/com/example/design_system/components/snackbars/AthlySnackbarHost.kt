package com.example.design_system.components.snackbars

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.common.ui.snackbars.AthlySnackbarConfig
import com.example.common.ui.snackbars.SnackbarSeverity
import com.example.design_system.theme.theme.mShapes

@Composable
fun AthlySnackbarHost(
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
) {
    SnackbarHost(
        hostState = snackbarHostState,
        modifier = modifier
    ) { data ->
        val visual = data.visuals as? AthlySnackbarConfig
        val severity = visual?.severity ?: SnackbarSeverity.Info

        Snackbar(
            snackbarData = data,
            shape = mShapes.medium,
            containerColor = severity.containerColor,
            contentColor = severity.contentColor,
            actionContentColor = severity.actionColor,
            dismissActionContentColor = severity.contentColor,
            actionOnNewLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
        )
    }
}