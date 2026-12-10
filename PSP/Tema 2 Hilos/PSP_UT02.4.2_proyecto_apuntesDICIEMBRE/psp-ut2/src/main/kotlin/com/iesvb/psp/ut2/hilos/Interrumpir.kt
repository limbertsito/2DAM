package com.iesvb.psp.ut2.hilos

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// Interrumpir.kt · Pedir a un hilo que termine con interrupt() (apartado 2.3)
fun main() {
    val repartidor = thread(name = "repartidor") {
        var entregas = 0
        try {
            while (true) {
                Thread.sleep(200)                // simula una entrega
                entregas++
                log("entrega $entregas hecha")
            }
        } catch (e: InterruptedException) {
            log("me piden parar: termino tras $entregas entregas")
        }
    }
    Thread.sleep(700)
    log("interrumpo al repartidor")
    repartidor.interrupt()
    repartidor.join()
    log("¿sigue vivo? ${repartidor.isAlive}")
}
