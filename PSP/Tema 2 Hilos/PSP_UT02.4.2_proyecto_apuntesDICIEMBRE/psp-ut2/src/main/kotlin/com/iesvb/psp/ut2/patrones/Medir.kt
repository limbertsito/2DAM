package com.iesvb.psp.ut2.patrones

import java.util.concurrent.Executors
import java.util.concurrent.Future

// Medir.kt · ¿Cuánto se gana? Tareas de cálculo y tareas que esperan (apartado 7.5)
fun esPrimo(n: Int): Boolean {
    if (n < 2) return false
    var d = 2
    while (d * d <= n) {
        if (n % d == 0) return false
        d++
    }
    return true
}

class Tarea(val esCalculo: Boolean) : Runnable {
    override fun run() {
        if (esCalculo) {
            var primos = 0                            // tarea de CPU: contar primos
            for (n in 1..400_000) if (esPrimo(n)) primos++
        } else {
            Thread.sleep(200)                         // tarea que espera (red, disco…)
        }
    }
}

fun medir(esCalculo: Boolean, hilos: Int) {
    val pool = Executors.newFixedThreadPool(hilos)
    val inicio = System.currentTimeMillis()
    val pendientes = ArrayList<Future<*>>()
    for (i in 1..16) pendientes.add(pool.submit(Tarea(esCalculo)))
    for (p in pendientes) p.get()
    val ms = System.currentTimeMillis() - inicio
    pool.shutdown()
    val tipo = if (esCalculo) "cálculo" else "espera"
    println("%-8s 16 tareas con %2d hilos: %5d ms".format(tipo, hilos, ms))
}

fun main() {
    val nucleos = Runtime.getRuntime().availableProcessors()
    println("Núcleos: $nucleos")
    Tarea(true).run()                                 // calentamiento del JIT
    for (h in intArrayOf(1, nucleos, 16)) medir(true, h)
    for (h in intArrayOf(1, nucleos, 16)) medir(false, h)
}
