package com.example.domain.onboarding.models

sealed interface OnboardingState {
    data object Loading : OnboardingState
    data object Passed : OnboardingState
    data object NotPassed : OnboardingState
}