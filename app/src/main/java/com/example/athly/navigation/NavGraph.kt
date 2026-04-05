package com.example.athly.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.common.navigation.NavigationBase
import com.example.onboarding.navigation.OnboardingRoute
import com.example.onboarding.navigation.onboarding
import com.example.track.navigation.track

@Composable
internal fun NavGraph(
    startDestination: NavigationBase
) {
    val navController = rememberNavController()

    NavHost(
        startDestination = startDestination,
        navController = navController
    ) {
        onboarding(navController)

        track()
    }
}