package com.example.local.di.runs_db

import androidx.room.Room
import com.example.local.runs_db.RunsDb
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val runsDbModule = module {
    single {
        Room.databaseBuilder(
            context = androidContext(),
            name = "TracksDb",
            klass = RunsDb::class.java
        ).build().runsDao()
    }
}