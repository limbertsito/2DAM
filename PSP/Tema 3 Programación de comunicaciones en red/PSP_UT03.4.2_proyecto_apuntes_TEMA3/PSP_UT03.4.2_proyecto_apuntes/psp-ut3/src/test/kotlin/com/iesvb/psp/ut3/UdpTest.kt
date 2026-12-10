package com.iesvb.psp.ut3

import com.iesvb.psp.ut3.udp.ReceptorUdp
import com.iesvb.psp.ut3.udp.enviarDatagrama
import java.net.SocketTimeoutException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class UdpTest {
    @Test
    fun llegaUnDatagrama() {
        val receptor = ReceptorUdp(0)
        enviarDatagrama("pedido 1: 2 cuadernos", receptor.puerto)
        assertEquals("pedido 1: 2 cuadernos", receptor.recibir(2000))
        receptor.cerrar()
    }

    @Test
    fun llegaTodoPeroSinFijarElOrden() {
        // En localhost casi nunca se pierde nada, pero UDP no lo garantiza: se compara como conjunto
        val receptor = ReceptorUdp(0)
        val enviados = setOf("a", "b", "c")
        for (m in enviados) enviarDatagrama(m, receptor.puerto)
        val recibidos = HashSet<String>()
        for (i in 1..3) recibidos.add(receptor.recibir(2000))
        assertEquals(enviados, recibidos)
        receptor.cerrar()
    }

    @Test
    fun enviarSinReceptorNoFalla() {
        // Puerto 5002 sin nadie escuchando (o con alguien): el envío UDP no lanza ningún error
        enviarDatagrama("nadie escucha", 5002)
    }

    @Test
    fun sinNadaQueRecibirSeAgotaElTiempo() {
        val receptor = ReceptorUdp(0)
        assertFailsWith<SocketTimeoutException> { receptor.recibir(200) }
        receptor.cerrar()
    }
}
