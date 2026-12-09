package com.example.objetosperdidos.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.objetosperdidos.modelo.ObjetoPerdido
import com.example.objetosperdidos.ui.ObjetosUiState

@Composable
fun PantallaObjetos(
    uiState: ObjetosUiState,
    onCategoriaSeleccionada: (String) -> Unit,
    onObjetoSeleccionado: (ObjetoPerdido) -> Unit,
    onVerTodos: () -> Unit,
    modifier: Modifier = Modifier
){Column(
    modifier = modifier
        .fillMaxSize()
        .padding(16.dp)
) {
    Text(
        text = "Objetos perdidos del instituto",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )

    SelectorCategorias(
        categoriaSeleccionada = uiState.categoriaSeleccionada,
        onCategoriaSeleccionada = onCategoriaSeleccionada
    )

    Spacer(modifier = Modifier.height(16.dp))

    if (uiState.listaFiltrada.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Todavía no hay objetos de esta categoría",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onVerTodos) {
                Text("Ver todos")
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(uiState.listaFiltrada) { objeto ->
                val esElSeleccionado = (objeto == uiState.objetoSeleccionado)

                TarjetaObjeto(
                    Objeto = objeto,
                    esSeleccionado = esElSeleccionado,
                    onClick = { onObjetoSeleccionado(objeto) }
                )

                if (esElSeleccionado) {
                    Spacer(modifier = Modifier.height(8.dp))
                    FichaDescripcion(objeto = objeto)
                }
            }
        }
    }
}

}