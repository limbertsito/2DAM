package com.example.mihucha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mihucha.datastore.HuchaDataStore
import com.example.mihucha.ui.HuchaViewModel
import com.example.mihucha.ui.HuchaPantalla
import com.example.mihucha.ui.theme.HuchaVirtualTheme
import com.example.mihucha.ui.theme.MiHuchaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val almacen = HuchaDataStore(applicationContext)
        setContent {
            HuchaVirtualTheme {
                val viewModel: HuchaViewModel = viewModel(
                    factory = viewModel() {
                        initializer<HuchaViewModel>{
                            HuchaViewModel(almacen)
                        }
                    }
                )

                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                HuchaPantalla(
                    uiState = uiState,
                    onIngresar = { cantidad -> viewModel.ingresarDinero(cantidad) },
                    onRetirar = { viewModel.retirarDinero() },
                    onCambiarObjetivo = { nuevoObjetivo -> viewModel.cambiarObjetivo(nuevoObjetivo) },
                    onVaciar = { viewModel.vaciarHucha() }
                )
            }
        }
    }
}

