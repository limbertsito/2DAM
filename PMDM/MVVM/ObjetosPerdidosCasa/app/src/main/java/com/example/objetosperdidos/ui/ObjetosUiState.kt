package com.example.objetosperdidos.ui

import com.example.objetosperdidos.modelo.ObjetoPerdido
import com.example.objetosperdidos.modelo.listaObjetos

data class ObjetosUiState(
    val categoriaSeleccionada: String = "Todos",
    val listaFiltrada: List<ObjetoPerdido> = listaObjetos,
    val objetoSeleccionado: ObjetoPerdido? = null

)