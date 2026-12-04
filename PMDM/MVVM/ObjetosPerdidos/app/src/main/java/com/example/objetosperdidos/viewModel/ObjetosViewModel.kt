package com.example.objetosperdidos.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.objetosperdidos.ui.ObjetoUiState

class ObjetosViewModel: ViewModel() {

    var estado by mutableStateOf(ObjetoUiState())
}