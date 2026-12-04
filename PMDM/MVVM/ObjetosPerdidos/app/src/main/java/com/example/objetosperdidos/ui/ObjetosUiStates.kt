package com.example.objetosperdidos.ui

enum class Filtro(cadena:String){
    TODOS("Todos"),ROPA("Ropa"),MATERIAL("Material escolar"),TECNOLOGIA("Tecnología"),DEPORTE("Deporte")
}
//data class FiltroUiState (
//
//        )
data class ObjetoUiState(
    val listaObjetosVisibles: List<Objeto>,
    val categoriaActiva: Filtro?= null,
    val listaFiltros:List<Objeto>
)
data class Objeto(
    val nombre : String,
    val filtro: Filtro,
    val lugar: String,
    val descripcion: String
)