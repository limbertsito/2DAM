package com.iesvb.psp.ut2.depurar

import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals

// ContadorVisitasTest.kt · Probar código concurrente (apartado 9.4)
// Se repite muchas veces y se comprueba solo lo que es estable: el total, nunca el orden.
class ContadorVisitasTest {
    @Test
    fun ochoHilosRegistranTodasSusVisitas() {
        for (repeticion in 1..20) {                 // repetir aumenta la probabilidad de fallo
            val contador = ContadorVisitas()
            val hilos = ArrayList<Thread>()
            for (i in 1..8) {
                hilos.add(thread {
                    for (j in 1..10_000) contador.registrar()
                })
            }
            for (h in hilos) h.join()
            assertEquals(80_000, contador.total())
        }
    }
}
