package com.iesvb.psp.ut2.carrera

import kotlin.concurrent.thread

// Contador.kt · Condición de carrera: cuatro hilos incrementan el mismo contador (4.1)
val HILOS = 4
val VECES = 100_000

// Dato compartido, sin protección. @Volatile obliga a leerlo y escribirlo en memoria cada vez
// (sin él, el compilador JIT agrupa los incrementos y la carrera casi no se ve; apartado 3.4)
@Volatile
var visitas = 0

fun main() {
    for (intento in 1..5) {
        visitas = 0
        val hilos = ArrayList<Thread>()
        for (i in 1..HILOS) {
            hilos.add(thread {
                for (j in 1..VECES) visitas++
            })
        }
        for (h in hilos) h.join()
        println("Intento $intento: $visitas (esperado ${HILOS * VECES})")
    }
}
