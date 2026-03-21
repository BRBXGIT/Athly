package com.example.onboarding.onboarding

import androidx.compose.runtime.Immutable
import com.example.domain.onboarding.models.OnboardingState

@Immutable
data class OnboardingState(
    val currentStep: Int = 1,
    val totalSteps: Int = 5
)