package com.example.objetosperdidos.ui.vista

import androidx.compose.runtime.Composable
import com.example.objetosperdidos.utils.listaObjeto

@Composable
fun MostraTarjetas(){

    for (o in listaObjeto){
        tarjetaObjeto(o)
    }
}