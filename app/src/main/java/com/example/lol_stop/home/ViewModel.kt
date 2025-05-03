package com.example.lol_stop.home

import android.Manifest
import android.content.Context
import android.content.Context.SENSOR_SERVICE
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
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
import kotlin.math.sqrt

class ViewModel : ViewModel(), SensorEventListener {
    private lateinit var sensorManager: SensorManager
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private val _speed = mutableIntStateOf(0)
    val speed = _speed


    // Movement buffer for last 30s (1Hz GPS)
    private val movementBuffer = Array(30) { 0 }
    private var movementBufferIndex = 0

    private var decelStartTime = 0L
    private val sustainedDecelMillis = 200L
    private val _decelThreshold = mutableIntStateOf(3)
    val decelThreshold = _decelThreshold

    private val _minimumSpeed = mutableIntStateOf(5)
    val minimumSpeed = _minimumSpeed


    fun init(context: Context) {
        sensorManager = context.getSystemService(SENSOR_SERVICE) as SensorManager
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        startLocationUpdates(context)
        initSensors()
        PlaybackProvider.init(context)
    }

    private fun startLocationUpdates(context: Context) {
        val locationRequest =
            LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000L).build()

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                for (location in locationResult.locations) {
                    val speedKmph = if (location.speed < 1f) 0 else (location.speed * 3.6f).toInt()
                    _speed.intValue = speedKmph
                    movementBuffer[movementBufferIndex] = speedKmph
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

    fun onDecelerationThresholdChange(value: Int) {
        _decelThreshold.intValue = value
    }

    private fun initSensors() {
        sensorManager.getDefaultSensor(Sensor.TYPE_LINEAR_ACCELERATION)?.also {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_FASTEST
            )
        }
    }

    fun onDestroy() {
        sensorManager.unregisterListener(this)
        if (::locationCallback.isInitialized) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
        PlaybackProvider.onDestroy()
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LINEAR_ACCELERATION) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]
            val magnitude = sqrt(x * x + y * y + z * z)

            val moving = movementBuffer.average() >= minimumSpeed.intValue
            if (moving) {
                val decel = -magnitude
                val now = System.currentTimeMillis()
                if (decel <= _decelThreshold.intValue) {
                    if (decelStartTime == 0L) decelStartTime = now
                    if (now - decelStartTime > sustainedDecelMillis) {
                        PlaybackProvider.playMeme()
                    }
                } else {
                    decelStartTime = 0L
                }
            } else {
                decelStartTime = 0L
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}