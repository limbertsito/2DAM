package com.iesvb.psp.ut3.b5

import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.text.Charsets.UTF_8

// EmisorUdp.kt · B5.1: envía datagramas al puerto 5002 sin conectarse ni esperar respuesta
fun enviarDatagrama(texto: String, puerto: Int) {
    // TODO 1: DatagramSocket().use { socket -> … } (sin puerto: lo elige el sistema)
    // TODO 2: datos = texto.toByteArray(UTF_8)
    // TODO 3: paquete = DatagramPacket(datos, datos.size, InetAddress.getLoopbackAddress(), puerto)
    // TODO 4: socket.send(paquete)
}

fun main() {
    // TODO 5: tres avisos de la tienda tuyos y, el último, el texto FIN
    val mensajes = listOf("TODO", "FIN")
    for (m in mensajes) {
        enviarDatagrama(m, 5002)
        println("Enviado: $m")
    }
    println("Nadie ha confirmado nada: UDP no avisa si no hay nadie escuchando.")
}
