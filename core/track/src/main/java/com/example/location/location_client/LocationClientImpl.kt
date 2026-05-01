package com.example.location.location_client

import com.example.track.R
import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationManager
import android.os.Looper
import com.example.location.common.LocationExceptionValue
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch

class LocationClientImpl(
    private val context: Context,
    private val client: FusedLocationProviderClient
) : LocationClient {

    override fun getLocationUpdates(interval: Long): Flow<Location> {
        return callbackFlow {
            val locationManager: LocationManager =
                context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            val isGpsEnabled: Boolean =
                locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
            val isNetworkEnabled: Boolean =
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)

            when {
                !isGpsEnabled -> {
                    val message = context.getString(R.string.gps_exception_message)
                    throw LocationClient.LocationException(
                        message = message,
                        exception = LocationExceptionValue.GPS_DISABLED
                    )
                }
                !isNetworkEnabled -> {
                    val message = context.getString(R.string.network_exception_message)
                    throw LocationClient.LocationException(
                        message = message,
                        exception = LocationExceptionValue.NETWORK_DISABLED
                    )
                }
            }

            val request: LocationRequest = LocationRequest.create()
                .setInterval(interval)
                .setFastestInterval(interval)

            val locationCallback: LocationCallback = object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    super.onLocationResult(result)
                    result.locations.lastOrNull()?.let { location ->
                        launch { send(location) }
                    }
                }
            }

            @SuppressLint("MissingPermission")
            client.requestLocationUpdates(
                request,
                locationCallback,
                Looper.getMainLooper()
            )

            awaitClose {
                client.removeLocationUpdates(locationCallback)
            }
        }
    }
}