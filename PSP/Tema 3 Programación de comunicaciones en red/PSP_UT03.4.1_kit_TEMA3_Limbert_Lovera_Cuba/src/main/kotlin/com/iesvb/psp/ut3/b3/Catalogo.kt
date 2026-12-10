package com.iesvb.psp.ut3.b3

// Catalogo.kt · Los productos de la tienda, en memoria. Ya viene hecho: no hay que tocarlo.
// Los precios van en céntimos para evitar los errores de los decimales.
class Producto(val id: Int, val nombre: String, val centimos: Int, val stock: Int)

val productos = listOf(
    Producto(1, "Cuaderno A5", 350, 40),
    Producto(2, "Boligrafo azul", 90, 120),
    Producto(3, "Mochila escolar", 2490, 0),
    Producto(4, "Estuche", 625, 15),
)

fun buscarProducto(id: Int): Producto? {
    for (p in productos) {
        if (p.id == id) return p
    }
    return null
}

// 350 -> "3.50"
fun euros(centimos: Int): String = "%d.%02d".format(centimos / 100, centimos % 100)
