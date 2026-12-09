package com.example.objetosperdidos.ui.vista

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.objetosperdidos.modelo.ObjetoPerdido

@Composable
fun TarjetaObjeto(
    onClick : ()-> Unit,
    Objeto: ObjetoPerdido,
    esSeleccionado: Boolean,
    modifier: Modifier = Modifier

){
    val colorFondo = if (esSeleccionado) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    Card(
        onClick= onClick,
        colors = CardDefaults.cardColors(
            containerColor = colorFondo
        ),
        modifier= modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(Objeto.nombre,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(15.dp))
            Text(Objeto.lugar)
        }
    }

}