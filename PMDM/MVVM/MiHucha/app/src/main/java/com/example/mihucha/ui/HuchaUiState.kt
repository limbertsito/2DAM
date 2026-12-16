package com.example.mihucha.ui

val CANTIDADES_INGRESO = listOf(1, 5, 10)
val OBJETIVOS_DISPONIBLES = listOf(50, 100, 200)
const val CANTIDAD_RETIRO = 5
data class HuchaUiState(
    val saldo: Int = 0,
    val objetivo: Int = 100,
    val numeroIngresos: Int = 0

    ) {
    val progreso: Float
        get() = (saldo.toFloat() / objetivo).coerceIn(0f, 1f)

    val porcentaje: Long
        get() = saldo.toLong() * 100 / objetivo

    val dineroRestante: Int
        get()  = (objetivo - saldo).coerceAtLeast(0)

    val conseguido : Boolean
        get( )= saldo>= objetivo

    val puedeRetirar : Boolean
        get() = saldo>CANTIDAD_RETIRO

     }
