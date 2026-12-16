package com.example.mihucha.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mihucha.datastore.HuchaDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HuchaViewModel (
    private val almacen: HuchaDataStore
): ViewModel() {


    private val _uiState = MutableStateFlow(HuchaUiState())

    val uiState: StateFlow<HuchaUiState> = almacen.datos.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = HuchaUiState()
    )


    fun ingresarDinero(dinero: Int) {

        viewModelScope.launch {
            almacen.ingresar(dinero)
        }
    }

    fun retirarDinero() {
        viewModelScope.launch {
            almacen.retirar()
        }
    }

    fun cambiarObjetivo(nuevoObjetivo: Int) {
        viewModelScope.launch {
            almacen.cambiarObjetivo(nuevoObjetivo)
        }
    }

    fun vaciarHucha() {
        viewModelScope.launch {
            almacen.vaciarHucha()
        }
    }
}