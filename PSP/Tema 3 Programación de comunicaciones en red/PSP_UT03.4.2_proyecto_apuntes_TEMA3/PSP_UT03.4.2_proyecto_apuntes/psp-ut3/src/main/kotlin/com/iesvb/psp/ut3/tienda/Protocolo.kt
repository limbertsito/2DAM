package com.iesvb.psp.ut3.tienda

// Protocolo.kt · Qué responde la tienda a cada línea que recibe (apartado 7)
// Es una función normal, sin sockets: por eso se puede probar sin red.
class Respuesta(val texto: String, val cerrar: Boolean = false)

// [trozo:responder]
fun responder(linea: String): Respuesta {
    val partes = linea.trim().split(" ")
    val comando = partes[0].uppercase()
    when (comando) {
        "PRODUCTOS" -> {
            var lista = ""
            for (p in productos) {
                lista += (if (lista.isEmpty()) "" else ";") + "${p.id}=${p.nombre}"
            }
            return Respuesta("OK $lista")
        }
        "PRECIO", "STOCK" -> {
            if (partes.size < 2) return Respuesta("ERROR falta el identificador")
            val id = partes[1].toIntOrNull()
                ?: return Respuesta("ERROR identificador no valido: ${partes[1]}")
            val producto = buscarProducto(id)
                ?: return Respuesta("ERROR no existe el producto $id")
            return if (comando == "PRECIO") Respuesta("OK ${producto.precio()}")
            else Respuesta("OK ${producto.stock}")
        }
        "SALIR" -> return Respuesta("OK ADIOS", cerrar = true)
        "" -> return Respuesta("ERROR linea vacia")
        else -> return Respuesta("ERROR comando desconocido: $comando")
    }
}
// [/trozo]
