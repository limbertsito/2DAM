package com.iesvb.psp.ut2.datos

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// Buzon.kt · Esperar a una condición con wait() y notifyAll() (apartado 5.4)
// En Kotlin, wait y notifyAll se llaman sobre un java.lang.Object.
class Buzon {
    val cerrojo = Object()
    var mensaje = ""                                 // "" significa buzón vacío

    fun dejar(texto: String) {
        synchronized(cerrojo) {
            while (mensaje != "") cerrojo.wait()     // espera a que lo vacíen
            mensaje = texto
            cerrojo.notifyAll()
        }
    }

    fun recoger(): String {
        synchronized(cerrojo) {
            while (mensaje == "") cerrojo.wait()     // espera a que haya algo
            val texto = mensaje
            mensaje = ""
            cerrojo.notifyAll()
            return texto
        }
    }
}

fun main() {
    val buzon = Buzon()
    val cliente = thread(name = "cliente") {
        for (i in 1..3) log("recojo ${buzon.recoger()}")
    }
    for (factura in arrayOf("factura 1", "factura 2", "factura 3")) {
        buzon.dejar(factura)
        log("dejo $factura")
    }
    cliente.join()
}
