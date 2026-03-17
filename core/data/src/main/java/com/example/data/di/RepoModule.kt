package com.example.data.di

import com.example.data.onboarding.OnboardingRepoImpl
import com.example.domain.onboarding.repo.OnboardingRepo
import org.koin.dsl.module

val repoModule = module {
    single<OnboardingRepo> {
        OnboardingRepoImpl(get())
    }
}