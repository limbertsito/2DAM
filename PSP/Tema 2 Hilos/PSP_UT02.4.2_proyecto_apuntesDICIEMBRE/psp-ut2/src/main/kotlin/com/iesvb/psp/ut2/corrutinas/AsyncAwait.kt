package com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// AsyncAwait.kt · Dos consultas a la vez con async y await (apartado 8.2)
// suspend: la función puede pausarse (por ejemplo, en delay) sin bloquear el hilo.
suspend fun consultarStock(producto: String): Int {
    delay(500)
    return 12
}

suspend fun consultarPrecio(producto: String): Double {
    delay(700)
    return 19.95
}

fun main() {
    runBlocking {
        var inicio = System.currentTimeMillis()
        val stock = consultarStock("teclado")
        val precio = consultarPrecio("teclado")
        log("seguidas: $stock unidades a $precio €")
        val seguidas = System.currentTimeMillis() - inicio

        inicio = System.currentTimeMillis()
        val stockFuturo = async { consultarStock("teclado") }     // empieza ya
        val precioFuturo = async { consultarPrecio("teclado") }   // y esta también
        log("a la vez: ${stockFuturo.await()} unidades a ${precioFuturo.await()} €")
        val aLaVez = System.currentTimeMillis() - inicio

        println("Seguidas: $seguidas ms · A la vez: $aLaVez ms")
    }
}
