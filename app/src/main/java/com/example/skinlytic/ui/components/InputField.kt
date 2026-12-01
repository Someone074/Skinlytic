package com.example.skinlytic.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun InputField(valor: String, onChange: (String) -> Unit, etiqueta: Int, keyboardType: KeyboardType) {
    OutlinedTextField(
        value = valor,
        onValueChange = onChange,
        label = { Text(text = stringResource(id = etiqueta)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth().padding(start = 19.dp, top = 8.dp, end = 19.dp, bottom = 8.dp)
    )
}