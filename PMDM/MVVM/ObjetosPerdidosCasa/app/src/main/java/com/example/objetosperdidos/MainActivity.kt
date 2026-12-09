package com.example.objetosperdidos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.objetosperdidos.ui.theme.ObjetosPerdidosTheme
import com.example.objetosperdidos.ui.vista.PantallaObjetos
import com.example.objetosperdidos.view_model.ObjetosViewModel
class MainActivity : ComponentActivity() {
    private val viewModel: ObjetosViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ObjetosPerdidosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaObjetos(
                        uiState = viewModel.estado,
                        onCategoriaSeleccionada = { viewModel.seleccionarCategoria(it) },
                        onObjetoSeleccionado = { viewModel.seleccionarObjeto(it) },
                        onVerTodos = { viewModel.mostrarTodos() },
                        modifier = Modifier.padding(innerPadding)
                    )
                }

            }
        }
    }
}

