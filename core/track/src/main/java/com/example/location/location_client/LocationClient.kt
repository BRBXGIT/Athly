package com.example.location.location_client

import android.location.Location
import com.example.location.common.DataLocationException
import kotlinx.coroutines.flow.Flow

interface LocationClient {

    fun getLocationUpdates(interval: Long): Flow<Location>

    data class Exception(val value: DataLocationException) : kotlin.Exception()
}