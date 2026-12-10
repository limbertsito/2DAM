package psp.examen.reservas

// EXAMEN UT2 · Sala de reservas. La sala tiene un número fijo de plazas y varios clientes
// intentan reservar a la vez. P2: aquí está el fallo que tienes que corregir.

/** Una sala con [capacidad] plazas. Cada reserva guarda el nombre del cliente. */
open class Sala(val capacidad: Int) {
    private val reservas = ArrayList<String>()
    private var ocupadas = 0

    /**
     * Reserva una plaza para [cliente]. Devuelve true si la ha conseguido y false si la sala
     * está llena. Nunca puede haber más reservas que plazas.
     */
    @Synchronized
    open fun reservar(cliente: String): Boolean {
        // TODO P2 · Esta versión falla cuando varios hilos reservan a la vez (se venden más
        //   plazas de las que hay). Corrígela para que la comprobación y la reserva se hagan
        //   como un solo paso para cada hilo. No cambies lo que hace, solo cómo se protege.
        if (ocupadas >= capacidad) {

            return false
        }
        Thread.sleep(1) // simula la consulta al sistema de pagos
        reservas.add(cliente)
        ocupadas++
        return true
    }

    /** Plazas ocupadas (úsalo cuando los hilos ya hayan terminado). */
    fun plazasOcupadas(): Int = ocupadas

    /** Copia de la lista de reservas, en el orden en que se hicieron. */
    fun listaReservas(): List<String> = reservas.toList()
}
