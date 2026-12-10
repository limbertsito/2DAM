package com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

// CanalMutex.kt · Comunicar corrutinas con Channel y protegerlas con Mutex (apartado 8.5)
var sinProteger = 0
var protegido = 0
val mutex = Mutex()

fun main() {
    runBlocking {
        // Channel: como una BlockingQueue, pero suspende en vez de bloquear
        val pedidos = Channel<Int>(3)
        launch {
            for (id in 1..5) {
                pedidos.send(id)
                log("envío pedido $id")
            }
            pedidos.close()                           // no habrá más
        }
        val receptor = launch {
            for (id in pedidos) log("recibo pedido $id")
        }
        receptor.join()

        // Mutex: 1 000 corrutinas suman a la vez, repartidas en varios hilos
        val trabajos = ArrayList<Job>()
        for (i in 1..1_000) {
            trabajos.add(launch(Dispatchers.Default) {
                for (j in 1..100) {
                    sinProteger++
                    mutex.withLock { protegido++ }
                }
            })
        }
        for (t in trabajos) t.join()
        println("Sin proteger: $sinProteger · Con Mutex: $protegido (esperado 100000)")
    }
}
