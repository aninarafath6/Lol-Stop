package com.example.lol_stop.home

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.example.lol_stop.R
import com.example.lol_stop.home.views.ChooseAudioButton
import com.example.lol_stop.home.views.CurrentSpeed
import com.example.lol_stop.home.views.HomeHeader
import com.example.lol_stop.home.views.SliderSet
import com.example.lol_stop.ui.theme.Background
import com.example.lol_stop.ui.theme.Lol_stopTheme

class MainActivity : ComponentActivity() {
    private val vm: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestPermissions()
        vm.init(this)
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = false
        setContent {
            Lol_stopTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Background)
                ) { innerPadding ->
                    HomeUi(vm, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }

    private fun requestPermissions() {
        val permissionsToRequest = mutableListOf<String>()

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionsToRequest.add(Manifest.permission.ACCESS_FINE_LOCATION)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this, Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        if (permissionsToRequest.isNotEmpty()) {
            ActivityCompat.requestPermissions(
                this, permissionsToRequest.toTypedArray(), 1001
            )
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        vm.onDestroy()
    }
}


@Composable
fun HomeUi(
    vm: ViewModel, modifier: Modifier = Modifier
) {
    Column {
        Box(modifier = Modifier.weight(1f)) {
            Image(
                painter = painterResource(id = R.drawable.home_bg),
                contentDescription = "",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            horizontal = 12.dp,
                            vertical = 12.dp,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    HomeHeader()
                    CurrentSpeed(modifier = Modifier.weight(1f), vm)
                    ChooseAudioButton(modifier)
                }
            }
        }
        Column(modifier = Modifier.padding(24.dp)) {
            SliderSet(
                value = vm.minimumSpeed.intValue,
                onValueChanged = { vm.onMinSpeedChange(it.toInt()) },
                hint = "Minimum speed",
                unit = "Km/h",
                range = 20f..60f,
            )
            Spacer(modifier = Modifier.height(8.dp))
            SliderSet(
                value = vm.brakeThresholdMps.intValue,
                onValueChanged = {
                    vm.onBrakeThresholdChange(it.toInt())
                },
                hint = "Deceleration rate",
                unit = "m/s²",
                range = 6f..20f,
            )
        }
    }
}