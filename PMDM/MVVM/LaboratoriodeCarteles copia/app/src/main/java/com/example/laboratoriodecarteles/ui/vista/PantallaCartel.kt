package com.example.laboratoriodecarteles.ui.vista

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laboratoriodecarteles.view_model.CartelesViewModel
import java.util.Date

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PantallaCartel (
    // recibe el view Model
    viewModel: CartelesViewModel = viewModel()
){
    val uiState = viewModel.uiState
    Scaffold(
        topBar = {TopAppBar()}
    ){
        innerPadding->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {

            if (!uiState.publicado) {
                CampoTexto(uiState.tituloCartel,
                    onValueChange = {
                        nuevoTexto -> viewModel.OncambiarTitulo(nuevoTexto)
                })
                Spacer(Modifier.height(10.dp))
                SeleccionColores(
                    colorSeleccionado = uiState.imagenFondo,
                    onColorSeleccionado = { viewModel.OnColorSeleccionado(it) }
                )
                ChkFecha(
                    checked = uiState.incluirFecha,
                    onCheckedChange = { viewModel.onIncluirFechaCambio(it) }

                )
                if (uiState.incluirFecha) {
                    SelectorFecha(
                        fecha = uiState.fechaSeleccionada,
                        alElegir = { nuevaFecha ->
                            viewModel.OnfechaSeleccionada(nuevaFecha)
                        }
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            VistaPreviaCartel(
                viewModel.uiState.tituloCartel,
                viewModel.uiState.imagenFondo,
                viewModel.uiState.fechaSeleccionada,
                viewModel.uiState.incluirFecha
            )
            Spacer(Modifier.height(10.dp))
            if(!uiState.publicado){

                val tituloValido= uiState.tituloCartel.isNotBlank()
                val fechaValida= !uiState.incluirFecha || uiState.fechaSeleccionada != null
                val puedePublicar = tituloValido && fechaValida

                Button(
                    onClick = {
                        viewModel.OnPublicado(true)
                    },
                    enabled = puedePublicar
                ) {
                    Text("Publicar Cartel")
                }
            }else {
                Button(
                    onClick = {viewModel.OnVolveEditar()}
                ) {
                    Text("Volver a eeditar")
                }
            }
        }
    }
}

