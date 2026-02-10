package com.microsoftword12.com527_week4_maps.ui.comp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign

@Composable
fun StyledInputField(text: String, onSubmit: (String) -> Unit) {
    var userInput by remember { mutableStateOf("") }

    StyledText(text, MaterialTheme.colorScheme.onBackground)
    OutlinedTextField(value = userInput, onValueChange = {
        userInput = it
        onSubmit(userInput)
    }, singleLine = true, textStyle = TextStyle(
        color = MaterialTheme.colorScheme.onPrimary,
        textAlign = TextAlign.Center
    ), modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.onBackground), shape = MaterialTheme.shapes.small)

}