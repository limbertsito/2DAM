package com.iesvb.psp.ut2.carrera

import java.util.concurrent.ConcurrentHashMap
import kotlin.concurrent.thread

// VentasPorProducto.kt · Un mapa normal frente a uno concurrente (apartado 5.3)
val productos = arrayOf("teclado", "raton", "monitor", "cable")

// Cuatro hilos registran 25 000 ventas cada uno; devuelve el total registrado
fun contar(mapa: MutableMap<String, Int>): Int {
    val hilos = ArrayList<Thread>()
    for (i in 1..4) {
        hilos.add(thread {
            for (j in 1..25_000) {
                val producto = productos[j % 4]
                // merge suma 1 a lo que haya (o pone 1 si no había nada) en una sola operación
                mapa.merge(producto, 1, Integer::sum)
            }
        })
    }
    for (h in hilos) h.join()
    var total = 0
    for (cantidad in mapa.values) total += cantidad
    return total
}

fun main() {
    println("HashMap:           ${contar(HashMap())} (esperado 100000)")
    println("ConcurrentHashMap: ${contar(ConcurrentHashMap())} (esperado 100000)")
}
