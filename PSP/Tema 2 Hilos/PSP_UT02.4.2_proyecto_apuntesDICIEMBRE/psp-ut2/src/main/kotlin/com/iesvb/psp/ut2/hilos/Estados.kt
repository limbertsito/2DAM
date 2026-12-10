package com.iesvb.psp.ut2.hilos

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// Estados.kt · Los seis estados de Thread.State, provocados uno a uno (apartado 2.4)
val cerrojo = Any()

fun main() {
    // NEW: thread(start = false) crea el hilo sin arrancarlo
    val dormilon = thread(start = false, name = "dormilon") {
        Thread.sleep(500)
    }
    log("recién creado: ${dormilon.state}")                 // NEW
    dormilon.start()
    Thread.sleep(100)
    log("durmiendo: ${dormilon.state}")                     // TIMED_WAITING

    val esperador = thread(name = "esperador") {
        dormilon.join()
    }
    Thread.sleep(100)
    log("esperando a otro hilo: ${esperador.state}")        // WAITING

    val bloqueado: Thread
    synchronized(cerrojo) {                                  // main se queda el cerrojo
        bloqueado = thread(name = "bloqueado") {
            synchronized(cerrojo) { }
        }
        Thread.sleep(100)
        log("esperando un cerrojo: ${bloqueado.state}")     // BLOCKED
    }

    val ocupado = thread(name = "ocupado") {
        var suma = 0L
        for (i in 1..300_000_000) suma += i
    }
    log("calculando: ${ocupado.state}")                     // RUNNABLE

    dormilon.join()
    esperador.join()
    bloqueado.join()
    ocupado.join()
    log("al terminar: ${dormilon.state}")                   // TERMINATED
}
