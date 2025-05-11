package com.example.lol_stop.home.views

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
import com.example.lol_stop.ui.theme.InactiveSlider
import com.example.lol_stop.ui.theme.Slider
import com.example.lol_stop.ui.theme.SliderThumb
import com.example.lol_stop.ui.theme.TextColor
import com.example.lol_stop.ui.theme.gilroyBold

@Composable
fun SliderSet(
    value: Int,
    onValueChanged: (value: Float) -> Unit,
    range: ClosedFloatingPointRange<Float>,
    unit: String,
    hint: String,
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                hint,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .weight(1f)
                    .alpha(0.85f),
                style = TextStyle(
                    color = TextColor,
                    fontFamily = gilroyBold,
                    fontSize = 18.sp
                )
            )
            Text(
                "$value $unit",
                modifier = Modifier
                    .padding(start = 4.dp)
                    .alpha(0.5f),
                style = TextStyle(
                    color = TextColor,
                    fontFamily = gilroyBold,
                    fontSize = 16.sp
                )
            )
        }

        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChanged(it) },
            valueRange = range,
            steps = 5,
            colors = SliderDefaults.colors(
                thumbColor = SliderThumb,
                activeTrackColor = Slider,
                inactiveTrackColor = InactiveSlider,
            )
        )

    }
}
