package com.example.mihucha.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HuchaViewModel : ViewModel(){

    private val _uiState = MutableStateFlow(HuchaUiState())

    val uiState: StateFlow<HuchaUiState> = _uiState.asStateFlow()


    fun ingresarDinero(dinero: Int){

        _uiState.update {
            estadoActual -> estadoActual.copy(
                
            )
        }
    }
}