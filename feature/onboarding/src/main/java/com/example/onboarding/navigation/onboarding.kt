package com.example.onboarding.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.onboarding.onboarding.Onboarding
import com.example.onboarding.onboarding.OnboardingVM
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object OnboardingRoute

fun NavGraphBuilder.onboarding() = composable<OnboardingRoute> {
    val onboardingVM = koinViewModel<OnboardingVM>()

    val state by onboardingVM.state.collectAsStateWithLifecycle()

    Onboarding(state)
}