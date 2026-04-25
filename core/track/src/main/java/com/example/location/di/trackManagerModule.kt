package com.example.location.di

import com.example.location.track_manager.TrackInteractor
import com.example.location.track_manager.TrackInteractorImpl
import com.example.location.track_manager.TrackDataSource
import org.koin.dsl.module

val trackInteractorModule = module {
    single { TrackInteractorImpl() }

    single<TrackInteractor> { get<TrackInteractorImpl>() }
    single<TrackDataSource> { get<TrackInteractorImpl>() }
}