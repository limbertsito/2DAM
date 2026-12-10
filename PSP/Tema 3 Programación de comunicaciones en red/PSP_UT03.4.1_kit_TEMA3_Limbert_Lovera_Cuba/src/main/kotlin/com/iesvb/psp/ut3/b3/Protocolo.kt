package com.iesvb.psp.ut3.b3

// Protocolo.kt · B3.1: qué responde la tienda a cada línea. Es una función normal, sin sockets:
// por eso se puede probar sin red.
class Respuesta(val texto: String, val cerrar: Boolean = false)

fun responder(linea: String): Respuesta {
    val partes = linea.trim().split(" ")
    val comando = partes[0].uppercase()
    when (comando) {
        "AYUDA" -> return Respuesta("OK PRODUCTOS, PRECIO id, TOTAL id cantidad, BARATOS maximo, SALIR")
        "PRODUCTOS" -> {
            var lista = ""
            for (p in productos) {
                lista += (if (lista.isEmpty()) "" else ";") + "${p.id}=${p.nombre}"
            }
            return Respuesta("OK $lista")
        }
        // TODO 1: "PRECIO" -> OK <precio en euros>. Errores: falta el identificador, no es un número,
        //   no existe el producto (mira los textos exactos en el cuaderno). Usa toIntOrNull(),
        //   buscarProducto(id) y euros(céntimos)
        // TODO 2: "TOTAL" -> OK <precio × cantidad>. Errores: faltan argumentos, cantidad no válida
        //   (no es un número o es ≤ 0), no existe el producto, solo quedan N (cantidad > stock)
        // TODO 3: "BARATOS" -> OK con los productos cuyo precio en céntimos es ≤ máximo, como en PRODUCTOS
        // TODO 4: "SALIR" -> Respuesta("OK ADIOS", cerrar = true)
        "" -> return Respuesta("ERROR linea vacia")
        else -> return Respuesta("ERROR comando desconocido: $comando")
    }
}
