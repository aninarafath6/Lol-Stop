package com.example.lol_stop.home.views

import android.util.Range
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lol_stop.ui.theme.Slider
import com.example.lol_stop.ui.theme.SliderThumb
import com.example.lol_stop.ui.theme.TitleTextColor
import com.example.lol_stop.ui.theme.gilroyBold

@Composable
fun SliderSet(
    value: Int,
    onValueChanged: (value: Float) -> Unit,
    range: ClosedFloatingPointRange<Float>,
    unit: String,
    hint: String,
) {
    Column {
        Text(
            hint,
            modifier = Modifier.alpha(.8f),
            style = TextStyle(
                color = TitleTextColor,
                fontFamily = gilroyBold,
                fontSize = 18.sp
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Slider(
                modifier = Modifier.weight(1f),
                value = value.toFloat(),
                onValueChange = {
                    onValueChanged(it)
                },
                valueRange = range,
                steps = 5,
                colors = SliderDefaults.colors(
                    thumbColor = SliderThumb,
                    activeTrackColor = Slider
                ),
            )
            Text(
                "$value $unit",
                modifier = Modifier
                    .padding(start = 4.dp)
                    .alpha(0.5f),
                style = TextStyle(
                    color = TitleTextColor,
                    fontFamily = gilroyBold,
                    fontSize = 16.sp
                )
            )
        }
    }
}