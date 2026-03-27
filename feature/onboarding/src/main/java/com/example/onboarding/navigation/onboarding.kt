package com.example.onboarding.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.onboarding.onboarding.Onboarding
import com.example.onboarding.onboarding.OnboardingIntent
import com.example.onboarding.onboarding.OnboardingVM
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object OnboardingRoute

fun NavGraphBuilder.onboarding() = composable<OnboardingRoute> {
    val onboardingVM = koinViewModel<OnboardingVM>()

    val state by onboardingVM.state.collectAsStateWithLifecycle()

    BackHandler {
        val currentIndex = state.currentStep.onboardingStepType.typeToIndex()
        if (currentIndex != 0) {
            onboardingVM.sendIntent(OnboardingIntent.ChangeToPreviousPage)
        }
    }

    Onboarding(
        state = state,
        onIntent = onboardingVM::sendIntent
    )
}