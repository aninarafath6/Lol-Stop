package com.example.lol_stop.home

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.view.WindowCompat
import com.example.lol_stop.R
import com.example.lol_stop.home.views.HomeHeader
import com.example.lol_stop.ui.theme.Background
import com.example.lol_stop.ui.theme.Lol_stopTheme
import com.example.lol_stop.ui.theme.TextColor
import com.example.lol_stop.ui.theme.gilroyBold

class MainActivity : ComponentActivity() {
    private val vm: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestLocationPermission()
        vm.init(this)
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = true
        setContent {
            Lol_stopTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Background)
                ) { innerPadding ->
                    Box {
                        Image(
                            painter = painterResource(id = R.drawable.home_bg),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxHeight(.6f)
                                .fillMaxWidth()
                        )
                        HomeUi(vm, modifier = Modifier.padding(innerPadding))
                    }

                }
            }
        }
    }

    private fun requestLocationPermission() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1001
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
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(.6f)
                .padding(16.dp)
        ) {
            HomeHeader()
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "31",
                    style = TextStyle(
                        fontSize = 82.sp,
                        fontFamily = gilroyBold,
                        color = TextColor
                    )
                )
                Text(
                    "km/h",
                    style = TextStyle(
                        fontSize = 32.sp,
                        fontFamily = gilroyBold,
                        color = TextColor
                    )
                )
            }
        }
    }
}