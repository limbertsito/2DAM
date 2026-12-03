package psp.examen.reservas

import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

// EXAMEN UT2 · Sala de reservas con corrutinas. Completa P5a y P5b.

/** La misma sala, pero para corrutinas: reservar es una función suspend. */
open class SalaCorrutinas(val capacidad: Int) {
    private val mutex = Mutex()
    private var ocupadas = 0

    /**
     * Reserva una plaza: true si la consigue, false si la sala está llena. Nunca puede haber
     * más reservas que plazas, aunque muchas corrutinas reserven a la vez.
     */
    open suspend fun reservar(cliente: String): Boolean {
        // TODO P5a · Esta versión falla: entre comprobar y reservar hay una pausa (delay) en la
        //   que otras corrutinas se cuelan. Protégela con el mutex: mutex.withLock { ... }.
        mutex.withLock {
            if (ocupadas >= capacidad) {
                return false
            }
            delay(1) // simula la consulta al sistema de pagos
            ocupadas++
            return true
        }
    }


    /** Plazas ocupadas (úsalo cuando las corrutinas ya hayan terminado). */
    fun plazasOcupadas(): Int = ocupadas
}

/**
 * P5b · Una corrutina por cliente, todas a la vez. Cada una intenta reservar [intentos] veces y
 * devuelve cuántas ha conseguido. Devuelve el mapa cliente → reservas conseguidas.
 */
fun reservarConCorrutinas(sala: SalaCorrutinas, clientes: List<String>, intentos: Int): Map<String, Int> =
    runBlocking {
        // TODO P5b · Lanza TODAS las corrutinas con async antes de esperar a ninguna; después
        //   recoge cada resultado con await(), en el orden de los clientes.
        TODO("P5b: una corrutina por cliente")

    }
