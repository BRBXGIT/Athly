package com.example.common.ui.effects

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.common.ui.snackbars.AthlySnackbar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

private var snackbarJob: Job? = null

@Composable
fun HandleCommonUiEffects(
    effects: SharedFlow<CommonUiEffect?>,
    navController: NavController,
    snackbarHostState: SnackbarHostState,
) {
    val snackbarScope = rememberCoroutineScope()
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
                        scope = snackbarScope,
                        snackbar = effect.snackbarEffect.toAthlySnackbar(context)
                    )
                }
                CommonUiEffect.NavigateBack ->
                    navController.navigateUp()
                null -> snackbarJob?.cancel()
            }
        }
    }
}

@Composable
fun HandleCommonUiEffects(
    effects: SharedFlow<CommonUiEffect?>,
    snackbarHostState: SnackbarHostState,
) {
    val snackbarScope = rememberCoroutineScope()
    val context = LocalContext.current
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is CommonUiEffect.IntentTo ->
                    context.startActivity(effect.intent)
                is CommonUiEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        scope = snackbarScope,
                        snackbar = effect.snackbarEffect.toAthlySnackbar(context)
                    )
                }
                null -> snackbarJob?.cancel()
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

fun SnackbarHostState.showSnackbar(
    scope: CoroutineScope,
    snackbar: AthlySnackbar,
) {
    snackbarJob?.cancel()
    snackbarJob = scope.launch {
        val result = showSnackbar(snackbar)
        if (result == SnackbarResult.ActionPerformed) {
            snackbar.action?.invoke()
        }
    }
}