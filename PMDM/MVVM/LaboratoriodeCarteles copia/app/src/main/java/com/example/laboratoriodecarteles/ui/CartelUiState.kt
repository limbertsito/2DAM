package com.example.laboratoriodecarteles.ui

import java.time.LocalDate

data class CarteUiState(

    // Creamos variables inmutable para luego trabjar directamente desde la clase modelo con estos atrinbutos
    val tituloCartel : String  = "Jornada de puertas abiertas",
    val imagenFondo : FondoValor = FondoValor.INDIGO,
    val incluirFecha: Boolean= false,
    val fechaSeleccionada: LocalDate? = null,
    val publicado : Boolean = false

)
enum class FondoValor {
    INDIGO,TERRACOTA
}
data class Objeto(
    val nombre
)

