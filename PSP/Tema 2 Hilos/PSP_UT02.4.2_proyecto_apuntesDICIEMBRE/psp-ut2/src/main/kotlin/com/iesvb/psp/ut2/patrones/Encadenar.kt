package com.iesvb.psp.ut2.patrones

import com.iesvb.psp.ut2.log
import java.util.concurrent.CompletableFuture

// Encadenar.kt · CompletableFuture: tareas que se encadenan sin bloquear (apartado 7.3)
fun main() {
    val factura = CompletableFuture
        .supplyAsync {
            log("calculo el subtotal")
            50.0
        }
        .thenApply { subtotal ->
            log("añado el IVA")
            subtotal * 1.21
        }
    log("main no espera: sigue con otras cosas")
    println("Factura: %.2f €".format(factura.join()))
}
