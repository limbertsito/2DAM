package com.iesvb.psp.ut2.b6

import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

// AlmacenTest.kt · B6 guiado: pruebas 3 y 5 de la tabla de pruebas
// (código de partida: completa lo que indican los comentarios)
class AlmacenTest {
    // Prueba 3 · Stock nunca negativo: 8 hilos reservan del mismo almacén a la vez
    @Test
    fun ochoHilosNuncaVendenMasDeLoQueHay() {
        for (repeticion in 1..20) {                 // se repite: un fallo de carrera no sale siempre
            val almacen = Almacen("Madrid")
            val vendidas = AtomicInteger()
            // 1. Lanza 8 hilos (guárdalos en una lista); cada uno intenta 20 veces
            //    almacen.reservar(0, 1) y, si devuelve true, suma 1 a vendidas
            //    (8 × 20 = 160 intentos para solo STOCK_INICIAL unidades)
            // 2. Espera a los 8 hilos (join)
            // 3. Comprueba que no queda nada: assertEquals(0, almacen.consultar(0))
            // 4. Y que se vendió justo lo que había: assertEquals(STOCK_INICIAL, vendidas.get())
        }
    }

    // Prueba 5 · Sin interbloqueo: 10 000 traspasos en cada sentido a la vez
    @Test
    fun traspasosEnSentidosContrariosNoSeBloquean() {
        val leon = Almacen("Leon")
        val madrid = Almacen("Madrid")
        // 5. Lanza un hilo ida que haga 10 000 veces traspasar(leon, madrid, 1, 1)
        //    y otro vuelta que haga 10 000 veces traspasar(madrid, leon, 1, 1)
        // 6. Espéralos como mucho 10 segundos cada uno: ida.join(10_000)…
        // 7. assertFalse(ida.isAlive || vuelta.isAlive, "…"): si siguen vivos, hay interbloqueo
        // 8. Las unidades no se crean ni se pierden:
        //    assertEquals(2 * STOCK_INICIAL, leon.consultar(1) + madrid.consultar(1))
    }
}
