package com.example.location.di

import com.example.location.track_manager.TrackManager
import com.example.location.track_manager.TrackManagerImpl
import org.koin.dsl.module

val trackManagerModule = module {
    single<TrackManager> {
        TrackManagerImpl()
    }
}