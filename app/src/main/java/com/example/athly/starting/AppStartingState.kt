package com.example.athly.starting

import com.example.data.onboarding.models.OnboardingState

data class AppStartingState(
    val onboardingState: OnboardingState = OnboardingState.Loading
)
