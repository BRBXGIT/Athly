package com.example.athly.app

import android.app.Application
import com.example.local.di.dataStoreModule
import com.example.local.di.prefsManagerModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class KoinApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@KoinApp)
            modules(
                dataStoreModule,
                prefsManagerModule
            )
        }
    }
}