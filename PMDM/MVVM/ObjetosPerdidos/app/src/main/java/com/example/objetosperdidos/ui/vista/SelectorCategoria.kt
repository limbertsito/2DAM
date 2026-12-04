package com.example.objetosperdidos.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.ui.unit.dp
import com.example.objetosperdidos.ui.Filtro

@Composable
fun SelectorCategorias(
    filtroSeleccionado: Filtro, alCambiar: (Filtro)->Unit
){
    var opcionesFiltro= Filtro.entries

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        opcionesFiltro.forEach {
            it: Filtro ->
            item {
                FilterChip(
                    selected = filtroSeleccionado==it,
                    onClick = {alCambiar(it)},
                    label = {Text(it.name        )}
                )
            }
        }
    }
}