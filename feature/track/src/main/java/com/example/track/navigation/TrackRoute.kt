package com.example.track.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.navigation.NavigationBase
import com.example.track.track.Track
import kotlinx.serialization.Serializable

@Serializable
data object TrackRoute : NavigationBase

fun NavGraphBuilder.track() = composable<TrackRoute> {
    Track()
}