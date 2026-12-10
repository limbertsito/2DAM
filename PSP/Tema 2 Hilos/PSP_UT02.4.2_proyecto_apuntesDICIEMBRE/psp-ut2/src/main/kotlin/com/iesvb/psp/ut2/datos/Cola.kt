package com.iesvb.psp.ut2.datos

import com.iesvb.psp.ut2.log
import java.util.concurrent.LinkedBlockingQueue
import kotlin.concurrent.thread

// Cola.kt · Pasar datos de un hilo a otro con una cola segura entre hilos (apartado 3.3)
fun main() {
    val pedidos = LinkedBlockingQueue<String>()
    val almacen = thread(name = "almacen") {
        var pedido = pedidos.take()                     // espera si la cola está vacía
        while (pedido != "FIN") {
            log("preparo $pedido")
            pedido = pedidos.take()
        }
    }
    for (pedido in arrayOf("P-1", "P-2", "P-3")) {
        pedidos.put(pedido)
        log("encolo $pedido")
    }
    pedidos.put("FIN")                                   // aviso de que no hay más
    almacen.join()
}
