package com.example.track.logic.common.models

import androidx.compose.runtime.Stable
import kotlinx.collections.immutable.ImmutableList
import org.maplibre.geojson.Point

@Stable
interface UiRun {

    val timeSeconds: Long
    val distanceMeters: Float
    val pathPoints: ImmutableList<Point>
}