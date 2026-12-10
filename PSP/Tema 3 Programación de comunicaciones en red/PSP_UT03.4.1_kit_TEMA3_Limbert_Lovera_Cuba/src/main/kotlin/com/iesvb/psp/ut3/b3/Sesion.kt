package com.iesvb.psp.ut3.b3

import com.iesvb.psp.ut3.log
import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.Socket
import kotlin.text.Charsets.UTF_8

// Sesion.kt · La conversación con UN cliente; la usan todos los servidores de la tienda
fun atenderCliente(cliente: Socket, tiempoEsperaMs: Int) {
    try {
        cliente.use {
            // TODO B3.2: it.soTimeout = tiempoEsperaMs  (0 = esperar sin límite)
            log("Cliente conectado desde ${it.remoteSocketAddress}")
            val entrada = it.getInputStream().bufferedReader()
            val salida = PrintWriter(OutputStreamWriter(it.getOutputStream(), UTF_8), true)
            salida.println("OK Tienda lista. Escribe AYUDA para ver los comandos")
            while (true) {
                // TODO B3.2: envuelve readLine() en try { … } catch (e: SocketTimeoutException) { … }:
                //   en el catch, avisa al cliente con «ERROR tiempo agotado» y haz que linea sea null
                val linea = entrada.readLine()
                if (linea == null) break
                val respuesta = responder(linea)
                salida.println(respuesta.texto)
                if (respuesta.cerrar) break
            }
            log("Cliente desconectado")
        }
    } catch (e: IOException) {
        log("Conexión rota: ${e.message}")
    }
}
