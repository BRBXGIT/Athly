package com.example.location.track_service

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.location.Location
import android.os.IBinder
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import com.example.common.dispatchers.DispatcherQualifier
import com.example.common.formatters.formatDistanceKM
import com.example.common.formatters.formatTimeHMS
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import com.example.location.track_manager.TrackDataSource
import com.example.location.track_manager.TrackInteractor
import com.example.track.R
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class TrackService : Service(), KoinComponent {

    private val locationClient: LocationClient by inject()
    private val dispatcherIo: CoroutineDispatcher by inject(DispatcherQualifier.DispatcherIo)
    private val notificationManager: NotificationManager by inject()
    private val trackInteractor: TrackInteractor by inject()
    private val trackDataSource: TrackDataSource by inject()

    private val locationScope: CoroutineScope = CoroutineScope(SupervisorJob() + dispatcherIo)

    private var locationJob: Job? = null
    private var timerJob: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startLocationService()
            ACTION_STOP -> stopLocationService()
            ACTION_PAUSE -> pauseLocationService()
            RESTART_LOCATION_CLIENT -> observeLocation()
        }
        return super.onStartCommand(intent, flags, startId)
    }

    private fun startLocationService() {
        if (trackDataSource.trackingState.value == TrackingState.TRACKING) return

        val isFirstStart = trackDataSource.trackingState.value == TrackingState.STOPPED
        trackInteractor.updateTrackingState(TrackingState.TRACKING)

        if (isFirstStart) {
            startForeground(FOREGROUND_ID, buildNotification())
            startTimer()
            observeLocation()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = locationScope.launch {
            var lastTickTime = SystemClock.elapsedRealtime()

            while (trackDataSource.trackingState.value == TrackingState.TRACKING) {
                delay(1000L)
                val currentTime = SystemClock.elapsedRealtime()
                val timeDelta = currentTime - lastTickTime
                if (timeDelta >= 1000L) {
                    val secondsToAdd = (timeDelta / 1000L)
                    trackInteractor.addSeconds(secondsToAdd)
                    lastTickTime += (secondsToAdd * 1000L)
                    updateNotification()
                }
            }
        }
    }

    private fun observeLocation() {
        locationJob?.cancel()

        locationJob = locationClient
            .getLocationUpdates(2000L)
            .onEach { location ->
                if (trackDataSource.trackingState.value == TrackingState.TRACKING) {
                    handleLocationUpdate(location)
                }
            }
            .launchIn(locationScope)
    }

    private fun handleLocationUpdate(location: Location) {
        if (location.accuracy > 20f) return

        val currentPoints = trackDataSource.pathPoints.value
        if (currentPoints.isNotEmpty()) {
            val prevLocation = currentPoints.last()
            val distance = prevLocation.distanceTo(location)
            if (distance > 1.0) {
                trackInteractor.updateDistance(distance)
                trackInteractor.addPathPoint(location)
            }
        } else {
            trackInteractor.addPathPoint(location)
        }
    }

    private fun updateNotification() {
        notificationManager.notify(FOREGROUND_ID, buildNotification())
    }

    private fun buildNotification(): Notification {
        val timeFormatted = trackDataSource.timeSeconds.value.formatTimeHMS()
        val distanceKm = trackDataSource.distanceMeters.value.formatDistanceKM()
        val isPaused = trackDataSource.trackingState.value == TrackingState.PAUSED

        val contentText = getString(
            /* resId = */ R.string.tracking_notification_content,
            /* ...formatArgs = */ timeFormatted,
            distanceKm
        )

        val activityIntent = Intent(
            /* packageContext = */ this,
            /* cls = */ Class.forName("com.example.athly.app.MainActivity")
        ).apply {
            action = Intent.ACTION_MAIN
            addCategory(Intent.CATEGORY_LAUNCHER)
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            /* context = */ this,
            /* requestCode = */ 0,
            /* intent = */ activityIntent,
            /* flags = */ PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setContentTitle(getString(R.string.tracking_notification_title))
            .setContentText(contentText)
            .setSmallIcon(if (isPaused) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(pendingIntent)
            .build()
    }

    private fun pauseLocationService() {
        val currentState = trackDataSource.trackingState.value
        if (currentState == TrackingState.TRACKING) {
            trackInteractor.updateTrackingState(TrackingState.PAUSED)
            locationJob?.cancel()
            timerJob?.cancel()
        } else if (currentState == TrackingState.PAUSED) {
            trackInteractor.updateTrackingState(TrackingState.TRACKING)
            observeLocation()
            startTimer()
        }
        updateNotification()
    }

    private fun stopLocationService() {
        trackInteractor.reset()
        locationJob?.cancel()
        timerJob?.cancel()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() {
        super.onDestroy()
        locationScope.cancel()
    }

    companion object {
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val ACTION_PAUSE = "ACTION_PAUSE"
        const val RESTART_LOCATION_CLIENT = "RESTART_LOCATION_CLIENT"
        const val NOTIFICATION_CHANNEL_ID = "TRACKING_NOTIFICATION_CHANNEL_ID"
        const val NOTIFICATION_CHANNEL_NAME = "TRACKING_NOTIFICATION_CHANNEL_NAME"
        private const val FOREGROUND_ID = 1
    }
}