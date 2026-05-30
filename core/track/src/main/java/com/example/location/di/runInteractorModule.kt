package com.example.location.di

import com.example.location.run_manager.RunInteractor
import com.example.location.run_manager.RunInteractorImpl
import com.example.location.run_manager.RunDataSource
import org.koin.dsl.module

val runInteractorModule = module {
    single { RunInteractorImpl() }

    single<RunInteractor> { get<RunInteractorImpl>() }
    single<RunDataSource> { get<RunInteractorImpl>() }
}