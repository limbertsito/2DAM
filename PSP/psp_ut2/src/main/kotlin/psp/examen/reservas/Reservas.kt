package psp.examen.reservas

import kotlin.system.measureTimeMillis

// EXAMEN UT2 · Sala de reservas. Ya hecho: ejecuta las cinco versiones y muestra un informe.
// Cada una usa una sala nueva de 50 plazas y 8 clientes que intentan reservar 20 veces.

val CLIENTES = listOf("ana", "luis", "marta", "pablo", "sara", "diego", "lucia", "hugo")
const val PLAZAS = 50
const val INTENTOS = 20

private fun informe(titulo: String, reservas: Int, plazas: Int, ms: Long) {
    val aviso = if (reservas > PLAZAS) "  <-- SOBREVENTA" else ""
    println("%-32s reservas: %3d  plazas ocupadas: %3d  (%d ms)%s".format(titulo, reservas, plazas, ms, aviso))
}

fun main() {
    println("Sala de $PLAZAS plazas, ${CLIENTES.size} clientes, $INTENTOS intentos cada uno")

    var sala = Sala(PLAZAS)
    var ms = measureTimeMillis { esperarClientes(lanzarClientes(sala, CLIENTES, INTENTOS)) }
    informe("P1+P2  hilos", sala.listaReservas().size, sala.plazasOcupadas(), ms)

    sala = Sala(PLAZAS)
    val peticiones = CLIENTES.flatMap { c -> List(INTENTOS) { c } }
    var confirmadas = 0
    ms = measureTimeMillis { confirmadas = atenderConCola(sala, peticiones) }
    informe("P3     cola (confirmadas)", confirmadas, sala.plazasOcupadas(), ms)

    sala = Sala(PLAZAS)
    var porCliente: Map<String, Int> = emptyMap()
    ms = measureTimeMillis { porCliente = reservarConPool(sala, CLIENTES, INTENTOS, 4) }
    informe("P4     pool de 4 hilos", porCliente.values.sum(), sala.plazasOcupadas(), ms)
    println("       por cliente: $porCliente")

    val salaC = SalaCorrutinas(PLAZAS)
    ms = measureTimeMillis { porCliente = reservarConCorrutinas(salaC, CLIENTES, INTENTOS) }
    informe("P5     corrutinas", porCliente.values.sum(), salaC.plazasOcupadas(), ms)
    println("       por cliente: $porCliente")
}
