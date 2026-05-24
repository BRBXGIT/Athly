package com.example.athly.starting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.stateInEagerly
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppStartingVM(
    private val onboardingRepo: OnboardingRepo,
) : ViewModel() {

    private val _state = MutableStateFlow(AppStartingState())
    val state = _state.stateInEagerly(AppStartingState())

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