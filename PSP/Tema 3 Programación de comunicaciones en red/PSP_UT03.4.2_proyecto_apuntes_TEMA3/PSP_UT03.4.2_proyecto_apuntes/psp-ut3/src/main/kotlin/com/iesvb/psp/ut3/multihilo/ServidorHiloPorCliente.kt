package com.iesvb.psp.ut3.multihilo

import com.iesvb.psp.ut3.log
import com.iesvb.psp.ut3.tienda.atenderCliente
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

// ServidorHiloPorCliente.kt · Un hilo nuevo por cada cliente: el bucle principal solo acepta
// (apartado 8.2)
class ServidorHiloPorCliente(puerto: Int = 5003, private val tiempoEsperaMs: Int = 30_000) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    // Lo escriben varios hilos a la vez: AtomicInteger, como el contador de la UT2
    private val aceptados = AtomicInteger(0)
    val totalClientes: Int get() = aceptados.get()

    // [trozo:servir]
    fun servir() {
        log("Servidor con un hilo por cliente escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                val cliente = servidor.accept()
                val numero = aceptados.incrementAndGet()
                thread(name = "cliente-$numero") {          // el trabajo pasa a otro hilo
                    atenderCliente(cliente, tiempoEsperaMs)
                }                                            // y el bucle vuelve ya a accept()
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }
    // [/trozo]

    fun detener() = servidor.close()
}

fun main() {
    ServidorHiloPorCliente().servir()
}
