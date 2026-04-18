package com.example.location.track_service

import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.location.location_client.LocationClient
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import android.location.Location
import com.example.common.dispatchers.DispatcherQualifier
import com.example.location.R
import com.example.location.common.TrackingState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TrackService : Service(), KoinComponent {

    private val locationClient: LocationClient by inject()
    private val dispatcherIo: CoroutineDispatcher by inject(DispatcherQualifier.DispatcherIo)
    private val notificationManager: NotificationManager by inject()

    private val locationScope: CoroutineScope = CoroutineScope(SupervisorJob() + dispatcherIo)

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startLocationService()
            ACTION_STOP -> stopLocationService()
            ACTION_PAUSE -> pauseLocationService()
        }
        return super.onStartCommand(intent, flags, startId)
    }

    private fun startLocationService() {
        if (isTracking.value == TrackingState.TRACKING) return

        val isFirstStart = isTracking.value == TrackingState.STOPPED
        isTracking.value = TrackingState.TRACKING

        if (isFirstStart) {
            startTimer()
            observeLocation()
            startForeground(FOREGROUND_ID, buildNotification())
        }
    }

    private fun startTimer() {
        locationScope.launch {
            while (true) {
                delay(1000L)
                if (isTracking.value == TrackingState.TRACKING) {
                    timeSeconds.value++
                    updateNotification()
                }
            }
        }
    }

    private fun observeLocation() {
        locationClient
            .getLocationUpdates(2000L)
            .catch { e -> e.printStackTrace() }
            .onEach { location ->
                if (isTracking.value == TrackingState.TRACKING) {
                    handleLocationUpdate(location)
                }
            }
            .launchIn(locationScope)
    }

    private fun handleLocationUpdate(location: Location) {
        val currentPoints = pathPoints.value.toMutableList()
        if (currentPoints.isNotEmpty()) {
            val prevLocation = currentPoints.last()
            val distance = prevLocation.distanceTo(location)
            if (location.accuracy < 20 && distance > 1.0) {
                distanceMeters.value += distance
                currentPoints.add(location)
                pathPoints.value = currentPoints
            }
        } else {
            currentPoints.add(location)
            pathPoints.value = currentPoints
        }
    }

    private fun updateNotification() {
        notificationManager.notify(FOREGROUND_ID, buildNotification())
    }

    private fun buildNotification(): Notification {
        val timeFormatted = formatTime(timeSeconds.value)
        val distanceKm = "%.2f".format(distanceMeters.value / 1000)

        val contentText = getString(
            R.string.tracking_notification_content,
            timeFormatted,
            distanceKm
        )

        return NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setContentTitle(getString(R.string.tracking_notification_title))
            .setContentText(contentText)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            // TODO Add PendingIntent
            .build()
    }

    private fun pauseLocationService() {
        if (isTracking.value == TrackingState.TRACKING) {
            isTracking.value = TrackingState.PAUSED
        } else if (isTracking.value == TrackingState.PAUSED) {
            isTracking.value = TrackingState.TRACKING
        }
        updateNotification()
    }

    private fun stopLocationService() {
        isTracking.value = TrackingState.STOPPED
        timeSeconds.value = 0
        distanceMeters.value = 0f
        pathPoints.value = emptyList()

        stopForeground(true)
        stopSelf()
    }

    private fun formatTime(seconds: Long): String {
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return if (h > 0) "%02d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
    }

    override fun onDestroy() {
        super.onDestroy()
        locationScope.cancel()
    }

    companion object {
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val ACTION_PAUSE = "ACTION_PAUSE"
        const val NOTIFICATION_CHANNEL_ID = "TRACKING_NOTIFICATION_CHANNEL_ID"
        const val NOTIFICATION_CHANNEL_NAME = "TRACKING_NOTIFICATION_CHANNEL_NAME"
        private const val FOREGROUND_ID = 1

        val timeSeconds = MutableStateFlow(0L)
        val distanceMeters = MutableStateFlow(0f)
        val pathPoints = MutableStateFlow<List<Location>>(emptyList())
        val isTracking = MutableStateFlow(TrackingState.STOPPED)
    }
}