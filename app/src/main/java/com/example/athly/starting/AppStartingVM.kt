package com.example.athly.starting

import androidx.lifecycle.viewModelScope
import com.example.common.common.stateInEagerly
import com.example.common.logic.BaseMVIVM
import com.example.domain.onboarding.OnboardingRepo
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class AppStartingVM(
    private val onboardingRepo: OnboardingRepo,
) : BaseMVIVM<AppStartingState, Unit, Unit>(AppStartingState()) {

    override val state = _state.stateInEagerly(AppStartingState())

    init {
        observeOnboardingState()
    }

    private fun observeOnboardingState() {
        viewModelScope.launch {
            onboardingRepo.isOnboardingCompleted.collect { onboardingState ->
                _state.update { it.copy(domainOnboardingState = onboardingState) }
            }
        }
    }
}