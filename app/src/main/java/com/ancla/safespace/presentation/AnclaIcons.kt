package com.ancla.safespace.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.ancla.safespace.R

@Composable
internal fun SupportHeartIcon(color: Color, modifier: Modifier = Modifier.size(24.dp)) {
    Image(
        painter = painterResource(R.drawable.ic_nav_support),
        contentDescription = null,
        modifier = modifier,
        colorFilter = ColorFilter.tint(color),
    )
}
