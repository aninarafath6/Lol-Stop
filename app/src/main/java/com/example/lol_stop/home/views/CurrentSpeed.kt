package com.example.lol_stop.home.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lol_stop.home.ViewModel
import com.example.lol_stop.ui.theme.InactiveSlider
import com.example.lol_stop.ui.theme.TitleTextColor
import com.example.lol_stop.ui.theme.gilroyBold

@Composable
fun CurrentSpeed(modifier: Modifier, vm: ViewModel) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Row(modifier =
        Modifier
            .graphicsLayer {
                rotationX = 80f
                scaleY = 4.5f
                scaleX = 1.4f
                cameraDistance = 8f * density
                with(density) { translationY = 40.dp.toPx() }
                transformOrigin = TransformOrigin(.6f, 0.5f)
            }
            .clip(RoundedCornerShape(300.dp))
            .background(InactiveSlider.copy(alpha = .4f))
            .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center) {
            Text(
                vm.speed.intValue.toString(),
                style = TextStyle(
                    fontSize = 32.sp,
                    fontFamily = gilroyBold,
                    color = TitleTextColor
                )
            )
            Spacer(Modifier.width(4.dp))
            Text(
                "km/h",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = gilroyBold,
                    color = TitleTextColor
                )
            )
        }
    }
}