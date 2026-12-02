package com.iesvb.psp.ut2.patrones

import com.iesvb.psp.ut2.log
import java.util.concurrent.ArrayBlockingQueue
import kotlin.concurrent.thread
import kotlin.random.Random

// ProductorConsumidor.kt · La web recibe pedidos y tres empaquetadores los preparan (6.1)
class Pedido(val id: Int, val unidades: Int)

val FIN = Pedido(-1, 0)                // «píldora venenosa»: avisa de que no hay más pedidos

fun main() {
    val cola = ArrayBlockingQueue<Pedido>(5)        // capacidad 5: si se llena, la web espera

    val empaquetadores = ArrayList<Thread>()
    for (n in 1..3) {
        empaquetadores.add(thread(name = "empaquetador-$n") {
            var preparados = 0
            var pedido = cola.take()
            while (pedido.id != FIN.id) {
                Thread.sleep(pedido.unidades * 20L)  // tarda según las unidades
                preparados++
                pedido = cola.take()
            }
            log("termino: $preparados pedidos preparados")
        })
    }

    val web = thread(name = "web") {
        for (id in 1..20) cola.put(Pedido(id, Random.nextInt(1, 6)))
        for (n in 1..3) cola.put(FIN)               // una píldora por empaquetador
        log("20 pedidos recibidos")
    }

    web.join()
    for (e in empaquetadores) e.join()
    log("todos los pedidos preparados")
}
