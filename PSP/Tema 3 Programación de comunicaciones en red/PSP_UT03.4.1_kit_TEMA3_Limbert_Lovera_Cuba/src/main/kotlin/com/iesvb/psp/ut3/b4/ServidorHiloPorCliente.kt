package com.iesvb.psp.ut3.b4

import com.iesvb.psp.ut3.b3.atenderCliente
import com.iesvb.psp.ut3.log
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

// ServidorHiloPorCliente.kt · B4.2: un hilo nuevo por cada cliente; el bucle principal solo acepta
class ServidorHiloPorCliente(puerto: Int = 5003, private val tiempoEsperaMs: Int = 30_000) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    // Lo escriben varios hilos a la vez: AtomicInteger (UT2)
    private val aceptados = AtomicInteger(0)
    val totalClientes: Int get() = aceptados.get()

    fun servir() {
        log("Servidor con un hilo por cliente escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                val cliente = servidor.accept()
                // TODO 1: cuenta el cliente con aceptados.incrementAndGet() y guarda el número
                // TODO 2: lanza un hilo con thread(name = "cliente-$numero") { … } que ejecute
                //   atenderCliente(cliente, tiempoEsperaMs); el bucle vuelve enseguida a accept()
                atenderCliente(cliente, tiempoEsperaMs)      // así es el servidor bloqueante: cámbialo
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }

    fun detener() = servidor.close()
}

fun main() {
    ServidorHiloPorCliente().servir()
}
