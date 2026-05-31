package com.example.onboarding.di

import com.example.common.logic.dispatchers.DispatcherQualifier
import com.example.common.logic.BaseMVIVM
import com.example.onboarding.onboarding.OnboardingVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module

val onboardingModule = module {

    viewModel {
        OnboardingVM(
            onboardingRepo = get(),
            dispatcherIo = get(qualifier = DispatcherQualifier.DispatcherIo),
        )
    } bind BaseMVIVM::class
}