package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.b3.buscarProducto
import com.iesvb.psp.ut3.b3.euros
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

// Prueba de ejemplo (ya hecha): comprueba el catálogo del kit. Te sirve de modelo para las tuyas.
class CatalogoTest {
    @Test
    fun buscaPorIdentificador() {
        assertEquals("Cuaderno A5", buscarProducto(1)!!.nombre)
        assertNull(buscarProducto(99))
    }

    @Test
    fun formateaEnEuros() {
        assertEquals("3.50", euros(350))
        assertEquals("0.90", euros(90))
    }
}
