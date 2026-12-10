package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.tienda.responder
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// Pruebas del protocolo sin red: es una función normal
class ProtocoloTest {
    @Test
    fun productos() {
        val r = responder("PRODUCTOS")
        assertTrue(r.texto.startsWith("OK 1=Cuaderno A5;"))
    }

    @Test
    fun precioYStock() {
        assertEquals("OK 3.50", responder("PRECIO 1").texto)
        assertEquals("OK 0.90", responder("precio 2").texto)       // no distingue mayúsculas
        assertEquals("OK 0", responder("STOCK 3").texto)
        assertEquals("OK 15", responder("STOCK 4").texto)
    }

    @Test
    fun errores() {
        assertEquals("ERROR no existe el producto 9", responder("PRECIO 9").texto)
        assertEquals("ERROR identificador no valido: abc", responder("STOCK abc").texto)
        assertEquals("ERROR falta el identificador", responder("PRECIO").texto)
        assertEquals("ERROR comando desconocido: BORRAR", responder("borrar todo").texto)
        assertEquals("ERROR linea vacia", responder("").texto)
    }

    @Test
    fun salirCierra() {
        val r = responder("SALIR")
        assertEquals("OK ADIOS", r.texto)
        assertTrue(r.cerrar)
        assertFalse(responder("PRECIO 1").cerrar)
    }
}
