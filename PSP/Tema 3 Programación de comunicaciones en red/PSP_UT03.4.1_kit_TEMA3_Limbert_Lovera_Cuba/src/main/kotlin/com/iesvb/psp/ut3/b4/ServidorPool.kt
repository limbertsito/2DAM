package com.iesvb.psp.ut3.b4

import com.iesvb.psp.ut3.b3.atenderCliente
import com.iesvb.psp.ut3.log
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

// ServidorPool.kt · B4.3: cada cliente es una tarea de un ejecutor de hilos virtuales
class ServidorPool(puerto: Int = 5003, private val tiempoEsperaMs: Int = 30_000) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    // TODO 1: crea el ejecutor con Executors.newVirtualThreadPerTaskExecutor()
    private val pool: ExecutorService = TODO("crea el ejecutor de hilos virtuales")
    private val aceptados = AtomicInteger(0)
    val totalClientes: Int get() = aceptados.get()

    fun servir() {
        log("Servidor con pool de hilos virtuales escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                val cliente = servidor.accept()
                aceptados.incrementAndGet()
                // TODO 2: entrega el cliente al pool con pool.execute { … } (la tarea es atenderCliente)
                atenderCliente(cliente, tiempoEsperaMs)      // así es el servidor bloqueante: cámbialo
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }

    fun detener() {
        // TODO 3: cierra el ServerSocket (no se aceptan más clientes) y llama a pool.shutdown()
        //   (los clientes que ya estaban conectados terminan su conversación)
    }
}

fun main() {
    val tienda = ServidorPool()
    Runtime.getRuntime().addShutdownHook(Thread { tienda.detener() })
    tienda.servir()
}
