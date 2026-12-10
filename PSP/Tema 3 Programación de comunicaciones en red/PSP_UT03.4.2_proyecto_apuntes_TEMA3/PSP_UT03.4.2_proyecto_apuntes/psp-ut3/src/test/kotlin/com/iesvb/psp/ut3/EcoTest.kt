package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.eco.ServidorEco
import kotlin.test.Test
import kotlin.test.assertEquals

class EcoTest {
    @Test
    fun devuelveLoMismoQueRecibe() {
        val servidor = ServidorEco(0)            // puerto 0: el sistema elige uno libre
        val hilo = arrancar { servidor.servir() }
        ClientePrueba(servidor.puerto).use { c ->
            assertEquals("hola tienda", c.pedir("hola tienda"))
            assertEquals("segunda línea", c.pedir("segunda línea"))
        }
        servidor.detener()
        hilo.join(3000)
    }

    @Test
    fun atiendeUnClienteDetrasDeOtro() {
        val servidor = ServidorEco(0)
        arrancar { servidor.servir() }
        ClientePrueba(servidor.puerto).use { c -> assertEquals("uno", c.pedir("uno")) }
        ClientePrueba(servidor.puerto).use { c -> assertEquals("dos", c.pedir("dos")) }
        servidor.detener()
    }
}
