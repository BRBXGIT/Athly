package com.example.track.navigation

import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.navigation.NavigationBase
import com.example.domain.track.models.DomainLocationException
import com.example.home.R
import com.example.track.screen.Home
import com.example.track.screen.models.HomeIntent
import com.example.track.screen.vm.HomeVM
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object HomeRoute : NavigationBase

fun NavGraphBuilder.home() = composable<HomeRoute> {
    val vm = koinViewModel<HomeVM>()

    val state by vm.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    HandleLocationExceptions(vm.locationExceptions, snackbarHostState, vm::onIntent)

    Home(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = vm::onIntent
    )
}


@Composable
private fun HandleLocationExceptions(
    exceptions: SharedFlow<DomainLocationException?>,
    snackbarHostState: SnackbarHostState,
    onIntent: (HomeIntent) -> Unit,
) {
    val context = LocalContext.current
    val snackbarScope = rememberCoroutineScope()

    val gpsDisabledMessage = stringResource(R.string.gps_disabled_message)

    val settingResultRequest = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { activityResult ->
        val isOk = activityResult.resultCode == android.app.Activity.RESULT_OK
        if (isOk) {
            onIntent(HomeIntent.RestartLocation)
        } else {
            onIntent(HomeIntent.StopTraining)
            snackbarScope.launch {
                snackbarHostState.showSnackbar(
                    message = gpsDisabledMessage,
                    withDismissAction = true,
                    duration = SnackbarDuration.Indefinite,
                )
            }
        }
    }

    val lowAccuracyMessage = stringResource(R.string.low_accuracy_message)
    LaunchedEffect(exceptions) {
        exceptions.collect { exception ->
            when (exception) {
                DomainLocationException.GpsDisabled -> {
                    showGpsDialog(context, settingResultRequest)
                }
                null -> {
                    launch { snackbarHostState.currentSnackbarData?.dismiss() }
                }
                DomainLocationException.LowAccuracy -> {
                    launch {
                        snackbarScope.launch {
                            snackbarHostState.showSnackbar(
                                message = lowAccuracyMessage,
                                duration = SnackbarDuration.Indefinite,
                            )
                        }
                    }
                }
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