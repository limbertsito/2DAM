package com.iesvb.psp.ut3.b4

import com.iesvb.psp.ut3.b3.atenderCliente
import com.iesvb.psp.ut3.log
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException

// ServidorBloqueante.kt · B4.1: MAL a propósito. Atiende a un cliente hasta el final antes de
// aceptar otro, y no pone límite de espera (0): un cliente que no escribe deja esperando a los demás.
class ServidorBloqueante(puerto: Int = 5003) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    fun servir() {
        log("Servidor BLOQUEANTE escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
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
