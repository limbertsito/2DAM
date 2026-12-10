package com.iesvb.psp.ut3.tienda

import com.iesvb.psp.ut3.log
import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.Socket
import java.net.SocketTimeoutException
import kotlin.text.Charsets.UTF_8

// Sesion.kt · La conversación con UN cliente; la usan todos los servidores de la tienda
// (apartados 7 y 8)
// [trozo:sesion]
fun atenderCliente(cliente: Socket, tiempoEsperaMs: Int) {
    try {
        cliente.use {
            // 0 = esperar sin límite; si no, lanza SocketTimeoutException
            it.soTimeout = tiempoEsperaMs
            log("Cliente conectado desde ${it.remoteSocketAddress}")
            val entrada = it.getInputStream().bufferedReader()
            val salida = PrintWriter(OutputStreamWriter(it.getOutputStream(), UTF_8), true)
            salida.println("OK Tienda lista. Comandos: PRODUCTOS, PRECIO id, STOCK id, SALIR")
            while (true) {
                val linea = try {
                    entrada.readLine()               // null si el cliente ha cerrado
                } catch (e: SocketTimeoutException) {
                    salida.println("ERROR tiempo agotado")
                    null
                }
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
// [/trozo]
