package com.example.athly.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.onboarding.navigation.OnboardingRoute
import com.example.onboarding.navigation.onboarding

@Composable
internal fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        startDestination = OnboardingRoute,
        navController = navController
    ) {
        onboarding()
    }
}