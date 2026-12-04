package com.example.objetosperdidos.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.objetosperdidos.ui.Objeto

@Composable
fun tarjetaObjeto(objeto: Objeto){
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(25.dp)
    ) {
    Column(
        Modifier.fillMaxWidth()
            .padding(15.dp)
    ) {
        Text("${objeto.nombre.uppercase()}")
        Text("${objeto.filtro}")
    }

    }
}