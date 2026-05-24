package com.example.athly.starting

import com.example.domain.onboarding.models.DomainOnboardingState

data class AppStartingState(
    val domainOnboardingState: DomainOnboardingState = DomainOnboardingState.Loading
)
