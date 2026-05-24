package com.example.onboarding.di

import com.example.common.vm_utils.BaseMVIVM
import com.example.onboarding.onboarding.OnboardingVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val onboardingModule = module {

    viewModelOf(::OnboardingVM) bind BaseMVIVM::class
}