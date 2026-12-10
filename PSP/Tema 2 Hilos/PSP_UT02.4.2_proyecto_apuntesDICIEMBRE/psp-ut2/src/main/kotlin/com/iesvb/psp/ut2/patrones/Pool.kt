package com.iesvb.psp.ut2.patrones

import com.iesvb.psp.ut2.log
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.concurrent.TimeUnit

// Pool.kt · Un pool de 3 hilos procesa 8 pedidos: los hilos se reutilizan (6.2 y 7.1)
class ProcesarPedido(val id: Int) : Callable<String> {
    override fun call(): String {
        Thread.sleep(200)
        log("pedido $id procesado")
        return "P-$id OK"
    }
}

fun main() {
    val pool = Executors.newFixedThreadPool(3)
    val resultados = ArrayList<Future<String>>()
    for (id in 1..8) {
        resultados.add(pool.submit(ProcesarPedido(id)))   // submit devuelve un Future
    }

    for (r in resultados) println("Resultado: ${r.get()}")   // get espera a cada uno
    pool.shutdown()                                   // no acepta más tareas
    pool.awaitTermination(5, TimeUnit.SECONDS)        // espera a que acaben las que hay
    println("¿Pool terminado? ${pool.isTerminated}")
}
