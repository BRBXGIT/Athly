package com.example.track.navigation

import android.app.Activity
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.ui.effects.CommonUiEffect
import com.example.common.ui.effects.HandleCommonUiEffects
import com.example.common.ui.nav.NavigationBase
import com.example.common.ui.snackbars.SnackbarEffect
import com.example.common.ui.snackbars.SnackbarSeverity
import com.example.home.R
import com.example.track.logic.common.models.HomeUiEffect
import com.example.track.screen.Home
import com.example.track.screen.HomeVM
import com.example.track.screen.models.HomeIntent
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object HomeRoute : NavigationBase

fun NavGraphBuilder.home() = composable<HomeRoute> {
    val vm = koinViewModel<HomeVM>()

    val state by vm.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    HandleCommonUiEffects(
        effects = vm.commonUiEffects,
        snackbarHostState = snackbarHostState,
        onCommonUiEffect = vm::onCommonUiEffect
    )

    HandleHomeUiEffects(
        effects = vm.localUiEffects,
        onCommonUiEffect = vm::onCommonUiEffect,
        onIntent = vm::onIntent
    )

    Home(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = vm::onIntent
    )
}


@Composable
private fun HandleHomeUiEffects(
    effects: SharedFlow<HomeUiEffect?>,
    onCommonUiEffect: (CommonUiEffect) -> Unit,
    onIntent: (HomeIntent) -> Unit,
) {
    val context = LocalContext.current
    val activityResult = rememberGpsDialogActivityResult(onCommonUiEffect, onIntent)
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                HomeUiEffect.ShowGpsDialog -> {
                    showGpsDialog(
                        context = context,
                        settingResultRequest = activityResult
                    )
                }
                null -> {}
            }
        }
    }
}

private fun showGpsDialog(
    context: Context,
    settingResultRequest: ActivityResultLauncher<IntentSenderRequest>,
) {
    val locationRequest = LocationRequest.Builder(
        Priority.PRIORITY_HIGH_ACCURACY, 1000
    ).build()
    val builder = LocationSettingsRequest.Builder()
        .addLocationRequest(locationRequest)
        .setAlwaysShow(true)
    val client = LocationServices.getSettingsClient(context)
    val task = client.checkLocationSettings(builder.build())

    task.addOnFailureListener { ex ->
        if (ex is ResolvableApiException) {
            try {
                val intentSenderRequest = IntentSenderRequest
                    .Builder(ex.resolution.intentSender)
                    .build()
                settingResultRequest.launch(intentSenderRequest)
            } catch (_: Exception) {
                // Nothing
            }
        }
    }
}

@Composable
private fun rememberGpsDialogActivityResult(
    onCommonUiEffect: (CommonUiEffect) -> Unit,
    onIntent: (HomeIntent) -> Unit,
): ActivityResultLauncher<IntentSenderRequest> =
    rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { activityResult ->
        val isOk = activityResult.resultCode == Activity.RESULT_OK
        if (isOk) {
            onIntent(HomeIntent.RestartLocation)
        } else {
            onCommonUiEffect(
                CommonUiEffect.ShowSnackbar(
                    SnackbarEffect(
                        messageRes = R.string.gps_disabled_message,
                        severity = SnackbarSeverity.Error,
                    )
                )
            )
        }
    }