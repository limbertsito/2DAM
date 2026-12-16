package com.example.mihucha.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mihucha.R

@Composable
fun HuchaPantalla(
    uiState: HuchaUiState,
    onIngresar: (Int) -> Unit,
    onRetirar: () -> Unit,
    onCambiarObjetivo: (Int) -> Unit,
    onVaciar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Mi Hucha",
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Ingresos: ${uiState.numeroIngresos}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.End)
                )
            }

            TarjetaHucha(uiState = uiState)

            Text(
                text = "Elige tu objetivoo",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OBJETIVOS_DISPONIBLES.forEach { opcionObjetivo ->
                    FilterChip(
                        selected = uiState.objetivo == opcionObjetivo,
                        onClick = { onCambiarObjetivo(opcionObjetivo) },
                        label = { Text("$opcionObjetivo €") },
                    )
                }
            }

            Text(
                text = "Añadir dinero",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CANTIDADES_INGRESO.forEach { cantidad ->
                    Button(
                        onClick = { onIngresar(cantidad) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ $cantidad €")
                    }
                }
            }

            OutlinedButton(
                onClick = onRetirar,
                enabled = uiState.puedeRetirar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Retirar : $CANTIDAD_RETIRO €")
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = onVaciar,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text("Vaciar hucha")
            }
        }
    }
}

@Composable
fun TarjetaHucha(
    uiState: HuchaUiState,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(25.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_hucha),
                contentDescription = "Hucha cerdito",
                modifier = Modifier.size(150.dp)
            )

            Text(
                text = "Dinero ahorrado",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "${uiState.saldo} €",
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Text(
                text = "Objetivo: ${uiState.objetivo} €€",
            )

            LinearProgressIndicator(
                progress = { uiState.progreso },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${uiState.porcentaje}% conseguido",
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = if (uiState.conseguido) {
                    "¡¡Enhorabuena!! Has alcanzado tu objetivo"
                } else {
                    "Te faltan ${uiState.dineroRestante} € para conseguirlo,"
                },
                fontWeight = FontWeight.Medium
            )
        }
    }
}