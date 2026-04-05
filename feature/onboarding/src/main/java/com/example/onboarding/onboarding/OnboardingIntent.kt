package com.example.onboarding.onboarding

sealed interface OnboardingIntent {
    data object ChangeToPreviousPage : OnboardingIntent
    data object ChangeToNextPage : OnboardingIntent
    data class SetPage(val index: Int) : OnboardingIntent

    data object Finish : OnboardingIntent
}