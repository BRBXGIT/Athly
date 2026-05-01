package com.example.location.location_client

import android.location.Location
import com.example.location.common.LocationExceptionValue
import kotlinx.coroutines.flow.Flow

interface LocationClient {

    fun getLocationUpdates(interval: Long): Flow<Location>

    data class LocationException(
        override val message: String,
        val exception: LocationExceptionValue,
    ): Exception()
}