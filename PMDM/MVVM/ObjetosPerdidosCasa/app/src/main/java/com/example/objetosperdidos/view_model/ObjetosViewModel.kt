package com.example.objetosperdidos.view_model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.objetosperdidos.modelo.ObjetoPerdido
import com.example.objetosperdidos.modelo.listaObjetos
import com.example.objetosperdidos.ui.ObjetosUiState

class ObjetosViewModel : ViewModel() {
    var estado by mutableStateOf(ObjetosUiState())
        private set


    fun seleccionarCategoria(nuevaCategoria: String) {

        val nuevaLista = if (nuevaCategoria == "Todos") {
            listaObjetos
        } else {
            listaObjetos.filter { it.categoria == nuevaCategoria }
        }

        val nuevoObjetoElegido = if (nuevaLista.contains(estado.objetoSeleccionado)){
            estado.objetoSeleccionado
        }else{
            null
        }
        estado = estado.copy(
            categoriaSeleccionada = nuevaCategoria,
            listaFiltrada = nuevaLista,
            objetoSeleccionado = nuevoObjetoElegido
        )
    }
    fun seleccionarObjeto(objeto: ObjetoPerdido){
        estado=estado.copy(
            objetoSeleccionado = objeto
        )
    }
    fun mostrarTodos(){
        seleccionarCategoria("Todos")
    }
}