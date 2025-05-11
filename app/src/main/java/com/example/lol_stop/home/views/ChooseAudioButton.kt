package com.example.lol_stop.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lol_stop.R
import com.example.lol_stop.ui.theme.Background
import com.example.lol_stop.ui.theme.LightBorder
import com.example.lol_stop.ui.theme.TextColor
import com.example.lol_stop.ui.theme.gilroyBold

@Composable
fun ChooseAudioButton(modifier: Modifier) {
    Row(modifier = modifier.padding(bottom = 16.dp)) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(300.dp))
                .background(LightBorder)
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(300.dp))
                    .background(Background)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_sound),
                        contentDescription = "Play",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .width(24.dp)
                            .height(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Choose Audio",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontFamily = gilroyBold,
                            color = TextColor
                        )
                    )
                }
            }
        }
    }
}