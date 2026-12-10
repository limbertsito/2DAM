package com.iesvb.psp.ut3.multihilo

import com.iesvb.psp.ut3.log
import com.iesvb.psp.ut3.tienda.atenderCliente
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

// ServidorPool.kt · Cada cliente es una tarea de un ejecutor de hilos virtuales (apartado 8.3)
class ServidorPool(puerto: Int = 5003, private val tiempoEsperaMs: Int = 30_000) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    // [trozo:pool]
    // Un hilo virtual por tarea: baratos aunque se pasen casi todo el tiempo esperando al
    // cliente
    private val pool = Executors.newVirtualThreadPerTaskExecutor()
    // [/trozo]
    private val aceptados = AtomicInteger(0)
    val totalClientes: Int get() = aceptados.get()

    // [trozo:servir]
    fun servir() {
        log("Servidor con pool de hilos virtuales escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                val cliente = servidor.accept()
                aceptados.incrementAndGet()
                // la tarea es el cliente
                pool.execute { atenderCliente(cliente, tiempoEsperaMs) }
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }
    // [/trozo]

    // [trozo:detener]
    fun detener() {
        servidor.close()        // no se aceptan más conexiones
        // los clientes que ya estaban conectados terminan su conversación
        pool.shutdown()
    }
    // [/trozo]
}

fun main() {
    val tienda = ServidorPool()
    Runtime.getRuntime().addShutdownHook(Thread { tienda.detener() })
    tienda.servir()
}
