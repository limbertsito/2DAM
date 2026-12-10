package com.iesvb.psp.ut3.b3

import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.ConnectException
import java.net.InetAddress
import java.net.Socket
import kotlin.text.Charsets.UTF_8

// ClienteTienda.kt · Cliente de la tienda: lo que escribes en el teclado va al servidor (ya hecho)
fun main() {
    try {
        Socket(InetAddress.getLoopbackAddress(), 5003).use { socket ->
            val entrada = socket.getInputStream().bufferedReader()
            val salida = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
            println("< ${entrada.readLine()}")
            while (true) {
                val orden = readlnOrNull() ?: break
                salida.println(orden)
                val respuesta = entrada.readLine() ?: break
                println("< $respuesta")
                if (orden.trim().uppercase() == "SALIR") break
            }
        }
    } catch (e: ConnectException) {
        println("No he podido conectar con la tienda: ${e.message}")
    }
}
