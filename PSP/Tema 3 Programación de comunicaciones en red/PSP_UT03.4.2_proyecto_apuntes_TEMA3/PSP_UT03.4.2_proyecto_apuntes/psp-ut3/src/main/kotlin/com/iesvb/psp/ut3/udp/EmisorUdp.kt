package com.iesvb.psp.ut3.udp

import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.text.Charsets.UTF_8

// EmisorUdp.kt · Envía datagramas al puerto 5002 sin conectarse ni esperar respuesta
// (apartado 9)
// [trozo:enviar]
fun enviarDatagrama(texto: String, puerto: Int) {
    // puerto de origen elegido por el sistema
    DatagramSocket().use { socket ->
        val datos = texto.toByteArray(UTF_8)
        val destino = InetAddress.getLoopbackAddress()
        val paquete = DatagramPacket(datos, datos.size, destino, puerto)
        socket.send(paquete)                               // sale y no se sabe si llega
    }
}
// [/trozo]

fun main() {
    val mensajes = listOf("pedido 1: 2 cuadernos", "pedido 2: 1 mochila", "FIN")
    for (m in mensajes) {
        enviarDatagrama(m, 5002)
        println("Enviado: $m")
    }
    println("Nadie ha confirmado nada: UDP no avisa si no hay nadie escuchando.")
}
