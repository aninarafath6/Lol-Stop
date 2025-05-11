package com.example.lol_stop.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.lol_stop.R
import com.example.lol_stop.ui.theme.SliderThumb

@Composable
fun HomeHeader() {
    var checked = remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.app_logo),
            contentDescription = "Lol stop logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .width(40.dp)
                .height(40.dp)
        )
        Spacer(modifier = Modifier.weight(1f))

        Switch(
            modifier = Modifier.semantics { },
            checked = checked.value,
            colors = SwitchDefaults.colors(
                checkedTrackColor = SliderThumb,
                uncheckedTrackColor = com.example.lol_stop.ui.theme.InactiveSlider
            ),
            onCheckedChange = { checked.value = it }
        )
    }
}