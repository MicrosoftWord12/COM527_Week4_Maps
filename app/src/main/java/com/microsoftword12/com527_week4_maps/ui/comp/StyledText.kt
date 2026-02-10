package com.microsoftword12.com527_week4_maps.ui.comp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun StyledText(text: String, color: Color = MaterialTheme.colorScheme.onPrimary, modifier: Modifier = Modifier) {
    Text(text, color = color, fontSize = 12.sp, modifier = modifier)
}