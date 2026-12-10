package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.multihilo.ServidorBloqueante
import com.iesvb.psp.ut3.multihilo.ServidorHiloPorCliente
import com.iesvb.psp.ut3.multihilo.ServidorPool
import java.net.SocketTimeoutException
import java.util.concurrent.CountDownLatch
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class MultihiloTest {
    @Test
    fun elBloqueanteDejaEsperandoAlSegundoCliente() {
        val servidor = ServidorBloqueante(0)
        arrancar { servidor.servir() }
        ClientePrueba(servidor.puerto).use { lento ->
            assertTrue(lento.entrada.readLine()!!.startsWith("OK"))     // el primero está atendido
            // El segundo se conecta, pero el servidor no le dice nada mientras atiende al primero
            ClientePrueba(servidor.puerto, esperaMs = 500).use { segundo ->
                assertFailsWith<SocketTimeoutException> { segundo.entrada.readLine() }
            }
        }
        servidor.detener()
    }

    @Test
    fun elBloqueanteAtiendeAlSegundoCuandoElPrimeroSeVa() {
        val servidor = ServidorBloqueante(0)
        arrancar { servidor.servir() }
        val primero = ClientePrueba(servidor.puerto)
        primero.entrada.readLine()                           // el primero está atendido
        ClientePrueba(servidor.puerto).use { segundo ->      // espera en la cola del sistema
            primero.close()                                  // el primero se va...
            assertTrue(segundo.entrada.readLine()!!.startsWith("OK"))   // ...y ya atiende al segundo
        }
        servidor.detener()
    }

    @Test
    fun unHiloPorClienteAtiendeAVariosALaVez() {
        val servidor = ServidorHiloPorCliente(0)
        arrancar { servidor.servir() }
        variosALaVez(servidor.puerto)
        assertEquals(10, servidor.totalClientes)
        servidor.detener()
    }

    @Test
    fun elPoolAtiendeAVariosALaVez() {
        val servidor = ServidorPool(0)
        arrancar { servidor.servir() }
        variosALaVez(servidor.puerto)
        assertEquals(10, servidor.totalClientes)
        servidor.detener()
    }

    // Un cliente lento (conectado y callado) no impide que otros 10 sean atendidos.
    // No se fija en qué orden responde el servidor: solo que todos reciben su respuesta.
    private fun variosALaVez(puerto: Int) {
        ClientePrueba(puerto).use { lento ->
            lento.entrada.readLine()
            val correctos = AtomicInteger(0)
            val salida = CountDownLatch(1)
            val hilos = ArrayList<Thread>()
            for (n in 1..9) {
                hilos.add(thread {
                    salida.await()                                  // todos empiezan a la vez
                    ClientePrueba(puerto).use { c ->
                        c.entrada.readLine()
                        if (c.pedir("PRECIO 1") == "OK 3.50") correctos.incrementAndGet()
                    }
                })
            }
            salida.countDown()
            for (h in hilos) h.join(5000)
            assertEquals(9, correctos.get())
        }
    }
}
