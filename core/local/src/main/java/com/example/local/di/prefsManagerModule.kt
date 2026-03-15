package com.example.local.di

import com.example.local.onboarding.OnboardingPrefsManager
import com.example.local.onboarding.OnboardingPrefsManagerImpl
import org.koin.dsl.module

val prefsManagerModule = module {
    single<OnboardingPrefsManager> {
        OnboardingPrefsManagerImpl(
            dataStore = get(qualifier = DataStoreQualifier.Onboarding)
        )
    }
}