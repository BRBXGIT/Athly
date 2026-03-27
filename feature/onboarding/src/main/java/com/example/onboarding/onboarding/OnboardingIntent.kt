package com.example.onboarding.onboarding

sealed interface OnboardingIntent {
    data object ChangeToPreviousPage : OnboardingIntent
    data object ChangeToNextPage : OnboardingIntent
    data class UpdateIsEnabled(
        val stepType: OnboardingState.OnboardingStepType
    ) : OnboardingIntent
}