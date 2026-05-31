package com.example.athly.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.example.athly.di.appStartingModule
import com.example.common.logic.dispatchers.dispatchersModule
import com.example.common.logic.moshi.moshiModule
import com.example.common.logic.notifications.notificationManagerModule
import com.example.data.di.repoModule
import com.example.local.di.data_store.dataStoreModule
import com.example.local.di.prefs_manager.prefsManagerModule
import com.example.local.di.runs_db.runsDbModule
import com.example.location.di.locationClientModule
import com.example.location.di.runInteractorModule
import com.example.location.run_service.RunService
import com.example.onboarding.di.onboardingModule
import com.example.track.di.homeModule
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

internal class AthlyApp : Application() {

    private val notificationManager: NotificationManager by inject()

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@AthlyApp)
            modules(
                // Local
                dataStoreModule,
                prefsManagerModule,
                runsDbModule,
                // Location
                locationClientModule,
                runInteractorModule,
                // Common
                dispatchersModule,
                notificationManagerModule,
                moshiModule,
                // Repo
                repoModule,
                // Features
                onboardingModule,
                homeModule,
                // App
                appStartingModule
            )
        }

        val channel = NotificationChannel(
            RunService.NOTIFICATION_CHANNEL_ID,
            RunService.NOTIFICATION_CHANNEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)
    }
}