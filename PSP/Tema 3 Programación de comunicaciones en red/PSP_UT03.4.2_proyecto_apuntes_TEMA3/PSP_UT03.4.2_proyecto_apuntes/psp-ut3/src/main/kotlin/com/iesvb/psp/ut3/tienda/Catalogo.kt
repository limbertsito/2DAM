package com.iesvb.psp.ut3.tienda

// Catalogo.kt · Los productos de la tienda ficticia, en memoria (apartado 7)
// La lista es de solo lectura: se puede leer desde varios hilos sin sincronizar (UT2,
// apartado 6.3)
class Producto(val id: Int, val nombre: String, val centimos: Int, val stock: Int) {
    // 350 céntimos -> "3.50" (los precios en céntimos evitan los errores de los decimales)
    fun precio(): String = "%d.%02d".format(centimos / 100, centimos % 100)
}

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
