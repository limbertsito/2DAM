package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.tienda.ServidorTienda
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TiendaTest {
    @Test
    fun conversacionCompleta() {
        val tienda = ServidorTienda(0)
        arrancar { tienda.servir() }
        ClientePrueba(tienda.puerto).use { c ->
            assertTrue(c.entrada.readLine()!!.startsWith("OK Tienda lista"))   // saludo
            assertEquals("OK 3.50", c.pedir("PRECIO 1"))
            assertEquals("OK 0", c.pedir("STOCK 3"))
            assertEquals("ERROR no existe el producto 9", c.pedir("PRECIO 9"))
            assertEquals("OK ADIOS", c.pedir("SALIR"))
            assertNull(c.entrada.readLine())                                    // el servidor cierra
        }
        tienda.detener()
    }

    @Test
    fun cierraAlAgotarseElTiempo() {
        val tienda = ServidorTienda(0, tiempoEsperaMs = 300)
        arrancar { tienda.servir() }
        ClientePrueba(tienda.puerto).use { c ->
            c.entrada.readLine()                                  // saludo; después no enviamos nada
            assertEquals("ERROR tiempo agotado", c.entrada.readLine())
            assertNull(c.entrada.readLine())                      // y el servidor cuelga
        }
        tienda.detener()
    }

    @Test
    fun detenerHaceQueServirTermine() {
        val tienda = ServidorTienda(0)
        val hilo = arrancar { tienda.servir() }
        tienda.detener()
        hilo.join(3000)
        assertTrue(!hilo.isAlive)
    }
}
