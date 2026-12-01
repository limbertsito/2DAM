package com.example.laboratoriodecarteles.view_model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.laboratoriodecarteles.ui.CarteUiState
import com.example.laboratoriodecarteles.ui.FondoValor
import java.sql.Date
import java.time.LocalDate


class CartelesViewModel : ViewModel() {
    var  uiState by mutableStateOf(CarteUiState())
        private set


    // en todas las variable ahora trabajamos directamente con la data class
    // lo que nos permite acceder a los atributos que hemos creado cdntro de esta
    fun OncambiarTitulo(nuevoTitulo: String){
    uiState= uiState.copy(tituloCartel = nuevoTitulo)
    }
    fun OnColorSeleccionado(nuevoColor: FondoValor){
        uiState=uiState.copy(imagenFondo= nuevoColor)
    }
    fun OnfechaSeleccionada(cambiaFecha : LocalDate){
        uiState = uiState.copy(fechaSeleccionada = cambiaFecha)
    }
    fun OnPublicado(estaPublicado: Boolean ){
        uiState= uiState.copy(publicado = estaPublicado)
    }
    fun OnVolveEditar(){
        uiState= uiState.copy(publicado = false)

    }
    fun onIncluirFechaCambio(inlcuir: Boolean){
        uiState = uiState.copy(incluirFecha = inlcuir)

    }

}