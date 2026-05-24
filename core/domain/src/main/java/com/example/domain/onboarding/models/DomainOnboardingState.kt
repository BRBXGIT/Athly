package com.example.domain.onboarding.models

sealed interface DomainOnboardingState {
    data object Loading : DomainOnboardingState
    data object Passed : DomainOnboardingState
    data object NotPassed : DomainOnboardingState
}