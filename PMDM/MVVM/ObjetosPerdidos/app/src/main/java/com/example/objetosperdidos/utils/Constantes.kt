package com.example.objetosperdidos.utils

import com.example.objetosperdidos.ui.Filtro
import com.example.objetosperdidos.ui.Objeto

var listaObjeto: List<Objeto> = mutableListOf(
    Objeto(
        nombre = "Auriculares inalambricos",
        filtro = Filtro.TECNOLOGIA,
        lugar = "Biblioteca",
        descripcion = "Estuche blanco con una pegatina de\n" +
                "un gato en la tapa."
    ),
    Objeto(
        nombre = "Sudadera azul",
        filtro = Filtro.ROPA,
        lugar = "Gimnasio",
        descripcion = "Lleva las iniciales L. M. escritas en\n" +
                "la etiqueta interior."
    ),
    Objeto(
        nombre = "Cuaderno de dibujo",
        filtro = Filtro.MATERIAL,
        lugar = "Aula de Plastica",
        descripcion = "Tiene la portada negra y un dragón\n" +
                "dibujado en la primera página."
    ),
    Objeto(
        nombre = "Memoria USB",
        filtro = Filtro.TECNOLOGIA,
        lugar = "Aula de Informática",
        descripcion = "Carcasa roja con una cinta negra\n" +
                "para el llavero."
    ),
    Objeto(
        nombre = "Estuche verde",
        filtro = Filtro.MATERIAL,
        lugar = "Laboratorio",
        descripcion = "Contiene un bolígrafo de cuatro\n" +
                "colores y una regla pequeña."
    ),
    Objeto(
        nombre = "Bufanda de cuadros",
        filtro = Filtro.ROPA,
        lugar = "Salón de actos",
        descripcion = "Es gris y granate, con flecos en los\n" +
                "extremos."
    )



)