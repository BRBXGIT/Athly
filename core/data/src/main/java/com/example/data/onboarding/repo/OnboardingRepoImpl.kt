package com.example.data.onboarding.repo

import com.example.data.onboarding.models.OnboardingState
import com.example.data.onboarding.repo.OnboardingRepo
import com.example.local.onboarding.OnboardingPrefsManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OnboardingRepoImpl(
    private val onboardingPrefsManager: OnboardingPrefsManager
) : OnboardingRepo {

    override val isOnboardingCompleted: Flow<OnboardingState>
        get() = onboardingPrefsManager.isOnboardingCompleted
            .map { it.toOnboardingState() }

    override suspend fun saveOnboardingCompleted() {
        onboardingPrefsManager.saveOnboardingCompleted()
    }

    private fun Boolean?.toOnboardingState(): OnboardingState =
        when(this) {
            true -> OnboardingState.Passed
            false -> OnboardingState.NotPassed
            null -> OnboardingState.NotPassed
        }
}