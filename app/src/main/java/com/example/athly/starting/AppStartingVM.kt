package com.example.athly.starting

import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.stateInEagerly
import com.example.common.vm_utils.BaseMVIVM
import com.example.domain.onboarding.repo.OnboardingRepo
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