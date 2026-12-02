package com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

// Despachadores.kt · En qué hilos se ejecuta cada corrutina (apartado 8.3)
fun sumarHasta(n: Int): Long {
    var total = 0L
    for (i in 1..n) total += i
    return total
}

fun main() {
    runBlocking {
        launch { log("sin dispatcher: hereda el hilo de runBlocking") }
        launch(Dispatchers.Default) { log("Default: hilos para cálculo") }
        launch(Dispatchers.IO) { log("IO: hilos para esperar a disco o red") }

        // withContext ejecuta el bloque en otros hilos y devuelve el resultado
        val total = withContext(Dispatchers.Default) { sumarHasta(1_000_000) }
        log("withContext devuelve el resultado: $total")

        // Una corrutina puede cambiar de hilo al reanudarse tras una suspensión
        launch(Dispatchers.Default) {
            log("antes de delay")
            delay(100)
            log("después de delay (puede ser otro hilo)")
        }
    }
}
