package com.example.domain.onboarding.repo

import com.example.domain.onboarding.models.DomainOnboardingState
import kotlinx.coroutines.flow.Flow

interface OnboardingRepo {

    val isOnboardingCompleted: Flow<DomainOnboardingState>

    suspend fun saveOnboardingCompleted()
}