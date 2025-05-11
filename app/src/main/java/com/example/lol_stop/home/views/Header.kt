package com.example.lol_stop.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lol_stop.R
import com.example.lol_stop.home.ViewModel
import com.example.lol_stop.ui.theme.Accent
import com.example.lol_stop.ui.theme.gilroyBold
import com.example.lol_stop.ui.theme.gilroyMedium

@Composable
fun HomeHeader(vm: ViewModel) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = "Lol stop logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .width(100.dp)
                .height(40.dp)
                .wrapContentSize(align = Alignment.)
        )
        Text(
            buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        fontSize = 28.sp,
                        fontFamily = gilroyBold,
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    append("${vm.speed.intValue}")
                }
                withStyle(
                    style = SpanStyle(
                        fontSize = 14.sp,
                        fontFamily = gilroyMedium,
                        fontWeight = FontWeight.Medium
                    )
                ) {
                    append("/km")
                }
            }, style = TextStyle(color = Accent)
        )
    }
}