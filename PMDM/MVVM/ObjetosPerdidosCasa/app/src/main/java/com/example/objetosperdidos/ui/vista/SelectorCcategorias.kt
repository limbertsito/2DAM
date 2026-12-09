package com.example.objetosperdidos.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SelectorCategorias(
    categoriaSeleccionada: String,
    onCategoriaSeleccionada: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val categorias = listOf("Todos", "Tecnología", "Ropa", "Material escolar", "Deporte")

    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp,8.dp)

    ) {
        items(categorias) { categoria ->
            FilterChip(
                selected = (categoria == categoriaSeleccionada),
                onClick = { onCategoriaSeleccionada(categoria) },
                label = { Text(categoria) }
            )
        }
    }
}