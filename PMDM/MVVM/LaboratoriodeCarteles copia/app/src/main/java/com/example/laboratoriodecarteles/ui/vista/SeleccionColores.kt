      package com.example.laboratoriodecarteles.ui.vista

import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laboratoriodecarteles.ui.CarteUiState
import com.example.laboratoriodecarteles.ui.FondoValor
import kotlinx.serialization.descriptors.SerialKind

@Composable
fun SeleccionColores(
    colorSeleccionado: FondoValor,
    onColorSeleccionado : (FondoValor) -> Unit,

){

    Column (Modifier.fillMaxWidth()
        .padding(24.dp),
        Arrangement.Center,
        Alignment.CenterHorizontally){
        Text("Color de fondp:")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            Arrangement.spacedBy(10.dp),
            Alignment.CenterVertically
        ) {

            Button(
                onClick = { onColorSeleccionado(FondoValor.INDIGO) },
                colors = if (colorSeleccionado == FondoValor.INDIGO) {
                    ButtonDefaults.buttonColors()
                } else {
                    ButtonDefaults.filledTonalButtonColors()
                }
            ) {
                Text("Indigo")
            }

            Button(
                onClick = { onColorSeleccionado(FondoValor.TERRACOTA) },
                colors = if (colorSeleccionado == FondoValor.TERRACOTA) {
                    ButtonDefaults.buttonColors()
                } else {
                    ButtonDefaults.filledTonalButtonColors()
                }
            ) { Text("Terracota") }
        }
    }
}
