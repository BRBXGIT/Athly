package com.example.athly.app

import android.app.Application
import com.example.data.di.repoModule
import com.example.local.di.data_store.dataStoreModule
import com.example.local.di.prefs_manager.prefsManagerModule
import com.example.onboarding.di.onboardingModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class KoinApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@KoinApp)
            modules(
                // Local
                dataStoreModule,
                prefsManagerModule,
                // Repo
                repoModule,
                // Features
                onboardingModule,
            )
        }
    }
}