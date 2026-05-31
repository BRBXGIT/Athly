package com.example.common.ui.effects

import com.example.common.ui.nav.NavigationBase
import android.content.Intent
import androidx.compose.runtime.Immutable
import com.example.common.ui.snackbars.AthlySnackbarConfig
import com.example.common.ui.snackbars.SnackbarEffect

@Immutable
sealed interface CommonUiEffect {

    // Snackbars
    @JvmInline
    value class ShowSnackbar(val snackbarEffect: SnackbarEffect) : CommonUiEffect

    // Navigation
    @JvmInline
    value class Navigate(val route: NavigationBase) : CommonUiEffect
    data object NavigateBack : CommonUiEffect

    // Intents
    @JvmInline
    value class IntentTo(val intent: Intent) : CommonUiEffect
}