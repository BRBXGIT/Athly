package com.example.onboarding.onboarding

import androidx.compose.runtime.Immutable
import com.example.domain.onboarding.models.OnboardingState

@Immutable
data class OnboardingState(
    val onboardingState: OnboardingState = OnboardingState.Loading
)