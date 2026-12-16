package com.example.mihucha.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HuchaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HuchaUiState())

    val uiState: StateFlow<HuchaUiState> = _uiState.asStateFlow()


    fun ingresarDinero(dinero: Int) {

        _uiState.update { estadoActual ->
            estadoActual.copy(
                saldo = estadoActual.saldo + dinero,
                numeroIngresos = estadoActual.numeroIngresos + 1
            )
        }
    }

    fun retirarDinero() {
        _uiState.update { estadoActual ->
            if (estadoActual.puedeRetirar) {
                estadoActual.copy(
                    saldo = estadoActual.saldo - CANTIDAD_RETIRO
                )
            } else {
                estadoActual
            }
        }
    }

    fun cambiarObjetivo(nuevoObjetivo: Int) {
        _uiState.update { estadoActual ->
            estadoActual.copy(objetivo = nuevoObjetivo)
        }
    }

    fun vaciarHucha() {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                saldo = 0,
                numeroIngresos = 0
            )
        }
    }
}