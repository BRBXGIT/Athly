package com.example.location.run_manager

import android.location.Location
import com.example.location.common.DataLocationException
import com.example.location.common.DataRunState
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

interface RunDataSource {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val accuracy: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackState: StateFlow<DataRunState>
    val currentException: StateFlow<DataLocationException?>
}