package com.example.track.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.common.navigation.NavigationBase
import com.example.track.home.Home
import com.example.track.home.HomeVM
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object HomeRoute : NavigationBase

fun NavGraphBuilder.home() = composable<HomeRoute> {
    val vm = koinViewModel<HomeVM>()

    val state by vm.state.collectAsStateWithLifecycle()

    Home(
        state = state,
        onIntent = vm::sendIntent
    )
}