package com.example.lol_stop.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.example.lol_stop.R
import com.example.lol_stop.home.utils.PlaybackProvider
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import android.Manifest

class SpeedMonitorService : Service() {
    companion object {
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "speed_monitor_channel"
        private const val TAG = "SpeedMonitorService"
    }

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback

    private var lastSpeedKmph = 0
    private var lastSpeedTime = 0L

    private var minimumSpeed = 30
    private var brakeThresholdMps = 8

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        PlaybackProvider.init(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent != null) {
            minimumSpeed = intent.getIntExtra("MINIMUM_SPEED", minimumSpeed)
            brakeThresholdMps = intent.getIntExtra("BRAKE_THRESHOLD", brakeThresholdMps)
        }

        val notification = createNotification()

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                startForeground(
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }

            startLocationUpdates()
        } catch (e: Exception) {
            Log.e(TAG, "Error starting foreground service", e)
            stopSelf()
        }

        return START_STICKY
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Speed Monitor"
            val descriptionText = "Monitors vehicle speed"
            val importance = NotificationManager.IMPORTANCE_LOW
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }

            val notificationManager =
                getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Speed Monitoring Active")
            .setContentText("Monitoring your speed")
            .setSmallIcon(R.drawable.app_logo)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun startLocationUpdates() {
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000).build()

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                for (location in result.locations) {
                    val now = System.currentTimeMillis()
                    val currentSpeed = if (location.speed < 1f) {
                        0
                    } else {
                        (location.speed * 3.6f).toInt() // Convert m/s to km/h
                    }

                    if (lastSpeedTime > 0L) {
                        val timeDelta = (now - lastSpeedTime) / 1000.0 // convert ms to seconds
                        if (timeDelta > 0) { // Prevent division by zero
                            val speedDrop = lastSpeedKmph - currentSpeed
                            val decelRate = speedDrop / timeDelta
                            val moving =
                                currentSpeed >= minimumSpeed || lastSpeedKmph >= minimumSpeed

                            if (moving && speedDrop > 0 && decelRate >= brakeThresholdMps) {
                                Log.d(
                                    TAG,
                                    "Brake detected! Speed drop: $speedDrop km/h, Rate: $decelRate m/s², Current: $currentSpeed km/h"
                                )
                                PlaybackProvider.playMeme()
                            }
                        }
                    }

                    lastSpeedKmph = currentSpeed
                    lastSpeedTime = now
                }
            }
        }

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) ==
            PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) ==
            PackageManager.PERMISSION_GRANTED
        ) {

            try {
                fusedLocationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
                )
                Log.d(TAG, "Location updates started")
            } catch (e: Exception) {
                Log.e(TAG, "Failed to start location updates", e)
            }
        } else {
            Log.e(TAG, "Location permission not granted")
            stopSelf()
        }
    }

    override fun onDestroy() {
        try {
            if (::locationCallback.isInitialized) {
                fusedLocationClient.removeLocationUpdates(locationCallback)
                Log.d(TAG, "Location updates stopped")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error removing location updates", e)
        }

        PlaybackProvider.onDestroy()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}