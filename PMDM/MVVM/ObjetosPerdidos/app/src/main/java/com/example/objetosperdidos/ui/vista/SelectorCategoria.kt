package com.example.objetosperdidos.ui.vista

import androidx.compose.material3.FilterChip
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.fontResource
import com.example.objetosperdidos.ui.Filtro

@Composable
fun SelectorCategorias(
    filtroSeleccionado: Filtro, alCambiar: (Filtro)->Unit
){
     var elegido by remember { mutableStateOf(0) }
    var opcionesFiltro= Filtro.entries

    for (f in opcionesFiltro){
        FilterChip(

        )
    }
}