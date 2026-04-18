package com.example.data.di

import com.example.data.onboarding.repo.OnboardingRepoImpl
import com.example.data.onboarding.repo.OnboardingRepo
import com.example.data.track.repo.TrackRepo
import com.example.data.track.repo.TrackRepoImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repoModule = module {
    single<OnboardingRepo> {
        OnboardingRepoImpl(get())
    }
    single<TrackRepo> {
        TrackRepoImpl(androidContext(), get())
    }
}