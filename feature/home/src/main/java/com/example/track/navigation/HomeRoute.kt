package com.example.track.navigation

import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.collection.scatterSetOf
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.navigation.NavigationBase
import com.example.domain.track.models.TrackException
import com.example.home.R
import com.example.track.home.Home
import com.example.track.home.HomeIntent
import com.example.track.home.HomeVM
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object HomeRoute : NavigationBase

fun NavGraphBuilder.home() = composable<HomeRoute> {
    val vm = koinViewModel<HomeVM>()

    val state by vm.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    HandleLocationExceptions(vm.locationExceptions, snackbarHostState, vm::sendIntent)

    Home(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = vm::sendIntent
    )
}


@Composable
private fun HandleLocationExceptions(
    exceptions: Flow<TrackException>,
    snackbarHostState: SnackbarHostState,
    onIntent: (HomeIntent) -> Unit,
) {
    val context = LocalContext.current
    val snackbarScope = rememberCoroutineScope()

    val gpsRecommendationMessage = stringResource(R.string.turn_on_gps_recommendation)
    val wifiRecommendationMessage = stringResource(R.string.turn_on_wifi_recommendation)
    val allDisabledMessage = stringResource(R.string.all_disabled_message)

    var lastPendingException by remember { mutableStateOf<TrackException?>(null) }

    val settingResultRequest = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { activityResult ->
        if (activityResult.resultCode == android.app.Activity.RESULT_OK) {
            if (lastPendingException == TrackException.AllDisabled) {
                onIntent(HomeIntent.RestartLocation)
                snackbarHostState.sendSnackbar(wifiRecommendationMessage, snackbarScope)
            }
            if (lastPendingException == TrackException.NetworkDisabled) {
                snackbarHostState.sendSnackbar(wifiRecommendationMessage, snackbarScope)
            }
        } else {
            if (lastPendingException == TrackException.AllDisabled) {
                onIntent(HomeIntent.StopTraining)
                snackbarHostState.sendSnackbar(allDisabledMessage, snackbarScope)
            }
            if (lastPendingException == TrackException.GpsDisabled) {
                snackbarHostState.sendSnackbar(gpsRecommendationMessage, snackbarScope)
            }
        }
        lastPendingException = null
    }

    LaunchedEffect(exceptions) {
        exceptions.collect { exception ->
            when (exception) {
                TrackException.AllDisabled -> {
                    lastPendingException = exception
                    showGpsDialog(context, settingResultRequest)
                }
                TrackException.GpsDisabled -> {
                    lastPendingException = exception
                    showGpsDialog(context, settingResultRequest)
                }
                TrackException.NetworkDisabled ->
                    snackbarHostState.sendSnackbar(wifiRecommendationMessage, snackbarScope)
            }
        }
    }
}

private fun SnackbarHostState.sendSnackbar(
    message: String,
    scope: CoroutineScope,
    duration: SnackbarDuration = SnackbarDuration.Short
) {
    scope.launch {
        showSnackbar(
            message = message,
            withDismissAction = true,
            duration = duration,
        )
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