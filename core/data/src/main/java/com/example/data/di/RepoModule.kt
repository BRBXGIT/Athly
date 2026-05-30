package com.example.data.di

import com.example.data.onboarding.OnboardingRepoImpl
import com.example.data.run.RunRepoImpl
import com.example.data.run.SavedRunsRepoImpl
import com.example.domain.onboarding.OnboardingRepo
import com.example.domain.run.run.RunRepo
import com.example.domain.run.saved.SavedRunsRepo
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repoModule = module {
    single<OnboardingRepo> {
        OnboardingRepoImpl(get())
    }
    single<RunRepo> {
        RunRepoImpl(androidContext(), get())
    }
    single<SavedRunsRepo> {
        SavedRunsRepoImpl(get(), get())
    }
}