package com.example.laboratoriodecarteles.ui.vista

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CampoTexto(value: String,
               onValueChange :(String) -> Unit,
               modifier: Modifier= Modifier
){

    OutlinedTextField(
        value= value,
        onValueChange = onValueChange,
        label= { Text("Titulo del cartel")},
        placeholder = {Text("Jornadas de puertas abiertas")},
        modifier = modifier.fillMaxWidth()
    )
}