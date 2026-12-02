package com.iesvb.psp.ut2.datos

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// Visibilidad.kt · Un hilo que no ve un cambio hecho por otro (apartado 3.4)
// Sin @Volatile, el compilador JIT puede leer «abierta» una sola vez y no volver a mirarla.
class Tienda {
    var abierta = true                 // prueba a añadir @Volatile delante
}

fun main() {
    val tienda = Tienda()
    val cajero = thread(name = "cajero", isDaemon = true) {
        var ventas = 0L
        while (tienda.abierta) ventas++
        log("cierro la caja tras $ventas ventas")
    }
    Thread.sleep(1_000)
    tienda.abierta = false
    log("he cerrado la tienda")
    cajero.join(2_000)                 // espera como mucho 2 s
    if (cajero.isAlive) log("el cajero sigue trabajando: no ha visto el cambio")
    else log("fin")
}
