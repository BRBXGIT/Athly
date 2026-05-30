package com.example.athly.di

import com.example.athly.starting.AppStartingVM
import org.koin.dsl.module

internal val appStartingModule = module {
    single { AppStartingVM(onboardingRepo = get()) }
}