package com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// PrimerasCorrutinas.kt · launch, delay y runBlocking (apartados 8.1 y 8.2)
// runBlocking hace de puente entre main y las corrutinas: espera a que terminen todas.
fun main() {
    runBlocking {
        launch {
            for (i in 1..3) {
                delay(100)
                log("repartidor A: entrega $i")
            }
        }
        launch {
            for (i in 1..3) {
                delay(150)
                log("repartidor B: entrega $i")
            }
        }
        log("las dos corrutinas están lanzadas")
    }
}
