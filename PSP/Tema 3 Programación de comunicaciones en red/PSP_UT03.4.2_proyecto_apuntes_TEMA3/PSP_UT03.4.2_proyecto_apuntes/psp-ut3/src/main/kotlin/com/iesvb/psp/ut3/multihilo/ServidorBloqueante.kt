package com.iesvb.psp.ut3.multihilo

import com.iesvb.psp.ut3.log
import com.iesvb.psp.ut3.tienda.atenderCliente
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException

// ServidorBloqueante.kt · MAL a propósito: atiende a un cliente hasta el final antes de
// aceptar otro (8.1)
// Además no pone límite de espera (soTimeout 0): un cliente que no escribe nada deja a los
// demás esperando.
class ServidorBloqueante(puerto: Int = 5003) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    fun servir() {
        log("Servidor BLOQUEANTE escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                // no vuelve hasta que el cliente se va
                atenderCliente(servidor.accept(), 0)
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }

    fun detener() = servidor.close()
}

fun main() {
    ServidorBloqueante().servir()
}
