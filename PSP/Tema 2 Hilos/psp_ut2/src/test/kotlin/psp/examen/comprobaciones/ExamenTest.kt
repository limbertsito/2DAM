package psp.examen.comprobaciones

import psp.examen.reservas.CLIENTES
import psp.examen.reservas.FIN
import psp.examen.reservas.Sala
import psp.examen.reservas.SalaCorrutinas
import psp.examen.reservas.consumidor
import psp.examen.reservas.esperarClientes
import psp.examen.reservas.lanzarClientes
import psp.examen.reservas.productor
import psp.examen.reservas.reservarConCorrutinas
import psp.examen.reservas.reservarConPool
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Comprobaciones básicas: si salen en verde, cada paso FUNCIONA en lo más sencillo. La nota se pone
 * con otras pruebas más exigentes (varios hilos a la vez, tiempos...). Ejecútalas con el triángulo
 * verde junto a «class ExamenTest» o con  gradlew.bat test  (Windows) /  ./gradlew test  (Linux).
 */
class ExamenTest {
    @Test
    fun `P1 lanza un hilo por cliente y los espera`() {
        val sala = Sala(1000)
        val hilos = lanzarClientes(sala, CLIENTES, 2)
        assertEquals(CLIENTES.size, hilos.size)
        esperarClientes(hilos)
        assertTrue(hilos.none { it.isAlive }, "Quedan hilos vivos")
        assertEquals(CLIENTES.size * 2, sala.plazasOcupadas())
    }

    @Test
    fun `P2 una sala llena rechaza a quien llega despues (sin hilos)`() {
        val sala = Sala(3)
        val resultados = List(5) { sala.reservar("ana") }
        assertEquals(listOf(true, true, true, false, false), resultados)
    }

    @Test
    fun `P3 productor y consumidor procesan todas las peticiones`() {
        val cola = ArrayBlockingQueue<String>(100)
        productor(cola, listOf("ana", "luis", "marta"))
        assertEquals(4, cola.size, "Deben quedar 3 peticiones y FIN")
        assertEquals(FIN, cola.toList().last())
        assertEquals(3, consumidor(cola, Sala(10)))
    }

    @Test
    fun `P4 el pool devuelve una entrada por cliente`() {
        val r = reservarConPool(Sala(1000), CLIENTES, 3, 2)
        assertEquals(CLIENTES, r.keys.toList())
        assertEquals(CLIENTES.size * 3, r.values.sum())
    }

    @Test
    fun `P5 las corrutinas devuelven una entrada por cliente`() {
        val r = reservarConCorrutinas(SalaCorrutinas(1000), CLIENTES, 3)
        assertEquals(CLIENTES, r.keys.toList())
        assertEquals(CLIENTES.size * 3, r.values.sum())
    }
}
