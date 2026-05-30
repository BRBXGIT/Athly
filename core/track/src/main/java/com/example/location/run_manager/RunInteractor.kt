package com.example.location.run_manager

import android.location.Location
import com.example.location.common.DataLocationException
import com.example.location.common.DataRunState

interface RunInteractor {

    fun updateTrackingState(state: DataRunState)
    fun reset()
    suspend fun tickTimer(onUpdate: () -> Unit)
    suspend fun sendException(exception: DataLocationException)
    suspend fun processLocation(location: Location)
}