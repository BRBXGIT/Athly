package com.example.onboarding.di

import com.example.common.dispatchers.DispatcherQualifier
import com.example.common.vm_utils.BaseMVIVM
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