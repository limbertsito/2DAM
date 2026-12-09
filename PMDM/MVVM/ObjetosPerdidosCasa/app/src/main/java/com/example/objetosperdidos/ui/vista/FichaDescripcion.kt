package com.example.objetosperdidos.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.objetosperdidos.modelo.ObjetoPerdido

@Composable
fun FichaDescripcion(
    objeto: ObjetoPerdido,
    modifier: Modifier = Modifier
) {
    Card(

    ) {
        Column(
            modifier= Modifier,
            verticalArrangement = Arrangement.spacedBy(
                space = 10.dp,
                alignment = Alignment.CenterVertically
            )
        ) {
            Text(
                text = objeto.nombre,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text("Categoria: ${objeto.categoria}")
            Text("Lugar del hallazgo: ${objeto.lugar}")
            Text("Descripción: ${objeto.descripcion}")
        }
    }
}