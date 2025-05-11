package com.example.lol_stop.home.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.example.lol_stop.home.ViewModel
import com.example.lol_stop.ui.theme.TextColor
import com.example.lol_stop.ui.theme.gilroyBold

@Composable
fun CurrentSpeed(modifier: Modifier, vm: ViewModel) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            vm.speed.intValue.toString(),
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