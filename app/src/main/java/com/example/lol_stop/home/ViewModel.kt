package com.example.lol_stop.home

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Looper
import androidx.compose.runtime.mutableIntStateOf
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModel
import com.example.lol_stop.home.utils.PlaybackProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

class ViewModel : ViewModel() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback

    private val _speed = mutableIntStateOf(0)
    val speed = _speed

    private val movementBuffer = Array(30) { 0 }
    private var movementBufferIndex = 0

    private val _minimumSpeed = mutableIntStateOf(5)
    val minimumSpeed = _minimumSpeed

    private val _brakeThresholdMps = mutableIntStateOf(3)
    val brakeThresholdMps = _brakeThresholdMps

    private var lastSpeedKmph = 0
    private var lastSpeedTime = 0L

    fun init(context: Context) {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        startLocationUpdates(context)
        PlaybackProvider.init(context)
    }

    private fun startLocationUpdates(context: Context) {
        val locationRequest =
            LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000L).build()

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                for (location in locationResult.locations) {
                    val now = System.currentTimeMillis()
                    val currentSpeed = if (location.speed < 1f) 0 else (location.speed * 3.6f).toInt()

                    if (lastSpeedTime != 0L) {
                        val timeDeltaSec = (now - lastSpeedTime) / 1000.0
                        if (timeDeltaSec > 0) {
                            val speedDrop = lastSpeedKmph - currentSpeed
                            val decelRate = speedDrop / timeDeltaSec

                            val moving = movementBuffer.average() >= minimumSpeed.intValue
                            if (moving && speedDrop > 0 && decelRate >= brakeThresholdMps.intValue) {
                                PlaybackProvider.playMeme()
                            }
                        }
                    }

                    lastSpeedKmph = currentSpeed
                    lastSpeedTime = now

                    _speed.intValue = currentSpeed
                    movementBuffer[movementBufferIndex] = currentSpeed
                    movementBufferIndex = (movementBufferIndex + 1) % movementBuffer.size
                }
            }
        }

        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
            )
        }
    }

    fun onMinSpeedChange(value: Int) {
        _minimumSpeed.intValue = value
    }

    fun onBrakeThresholdChange(value: Int) {
        _brakeThresholdMps.intValue = value
    }

    fun onDestroy() {
        if (::locationCallback.isInitialized) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
        PlaybackProvider.onDestroy()
    }
}
