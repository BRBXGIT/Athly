package com.example.common.ui.effects

import android.util.Log
import androidx.appcompat.R
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.common.ui.snackbars.AthlySnackbar
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun HandleCommonUiEffects(
    effects: SharedFlow<CommonUiEffect?>,
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    onCommonUiEffect: (CommonUiEffect?) -> Unit,
) {
    val context = LocalContext.current
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is CommonUiEffect.IntentTo ->
                    context.startActivity(effect.intent)
                is CommonUiEffect.Navigate ->
                    navController.navigate(effect.route)
                is CommonUiEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        effect.snackbarEffect.toAthlySnackbar(context)
                    )
                }
                CommonUiEffect.NavigateBack ->
                    navController.navigateUp()
                null -> snackbarHostState.currentSnackbarData?.dismiss()
            }
        }
    }
}

@Composable
fun HandleCommonUiEffects(
    effects: SharedFlow<CommonUiEffect?>,
    snackbarHostState: SnackbarHostState,
    onCommonUiEffect: (CommonUiEffect?) -> Unit,
) {
    val context = LocalContext.current
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is CommonUiEffect.IntentTo ->
                    context.startActivity(effect.intent)
                is CommonUiEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        onCommonUiEffect = onCommonUiEffect,
                        snackbar = effect.snackbarEffect.toAthlySnackbar(context)
                    )
                }
                null -> snackbarHostState.currentSnackbarData?.dismiss()
                else -> Unit
            }
        }
    }
}

@Composable
fun HandleCommonUiEffects(
    effects: SharedFlow<CommonUiEffect?>,
    navController: NavController,
) {
    val context = LocalContext.current
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is CommonUiEffect.IntentTo ->
                    context.startActivity(effect.intent)
                is CommonUiEffect.Navigate ->
                    navController.navigate(effect.route)
                CommonUiEffect.NavigateBack ->
                    navController.navigateUp()
                else -> Unit
            }
        }
    }
}

@Composable
fun HandleCommonUiEffects(effects: SharedFlow<CommonUiEffect?>) {
    val context = LocalContext.current
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is CommonUiEffect.IntentTo ->
                    context.startActivity(effect.intent)
                else -> Unit
            }
        }
    }
}

private suspend fun SnackbarHostState.showSnackbar(
    onCommonUiEffect: (CommonUiEffect?) -> Unit,
    snackbar: AthlySnackbar,
) {
    val result = showSnackbar(snackbar)
    val removed = result == SnackbarResult.ActionPerformed ||
            result == SnackbarResult.Dismissed
    if (removed) onCommonUiEffect(null)
}