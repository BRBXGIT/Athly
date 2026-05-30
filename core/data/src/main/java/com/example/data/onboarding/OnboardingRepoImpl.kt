package com.example.data.onboarding

import com.example.domain.onboarding.models.DomainOnboardingState
import com.example.domain.onboarding.repo.OnboardingRepo
import com.example.local.onboarding.OnboardingPrefsManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class OnboardingRepoImpl(
    private val onboardingPrefsManager: OnboardingPrefsManager
) : OnboardingRepo {

    override val isOnboardingCompleted: Flow<DomainOnboardingState>
        get() = onboardingPrefsManager.isOnboardingCompleted
            .map { it.toOnboardingState() }

    override suspend fun saveOnboardingCompleted() {
        onboardingPrefsManager.saveOnboardingCompleted()
    }

    private fun Boolean?.toOnboardingState(): DomainOnboardingState =
        when(this) {
            true -> DomainOnboardingState.Passed
            false -> DomainOnboardingState.NotPassed
            null -> DomainOnboardingState.NotPassed
        }
}