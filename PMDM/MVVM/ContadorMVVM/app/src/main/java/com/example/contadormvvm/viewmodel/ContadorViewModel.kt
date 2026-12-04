package com.example.contadormvvm.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.contadormvvm.ui.ContadorUiState
import com.example.contadormvvm.utils.MAX
import com.example.contadormvvm.utils.MIN
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

//Constantes

class ContadorViewModel: ViewModel() {


    //Creamos la variable para poder acceder a tevaes de ella a los datos

    private val _uiState = MutableStateFlow(ContadorUiState())
    val uiState: StateFlow<ContadorUiState> = _uiState.asStateFlow()
    fun incrementar(){
        //Le cambiamos el valor de estado a la variable de estado que hemos declarado

        //Creamso una copia porque no ons deja porque es inmutbale
        //Creamso la copia del estado para poder alterarlo
        _uiState.update { estadoActual->
            if(estadoActual.contador>MIN){
                estadoActual.copy(
                    contador = estadoActual.contador+1,
                    numMovimientos = estadoActual.numMovimientos+1
                    //RETORNA ESTE ESTADO
                )
            }else{
                //RETORNA SIEMPRE ALGO
                estadoActual
            }
        }

    }
    fun decrementar(){//LA LAMBDA DEL UPADTE SIEMPRE DEVUELVE ALGO
        _uiState.update { estadoActual->
            if(estadoActual.contador>MAX){
                estadoActual.copy(
                    contador = estadoActual.contador-1,
                    numMovimientos = estadoActual.numMovimientos+1
                    //RETORNA ESTE ESTADO
                )
            }else{
                //RETORNA SIEMPRE ALGO
                estadoActual
            }
        }
    }
    fun reiniciar(){
        //Creamso el objeto de nuevo como estan inicalizados a 0
        //#Hay que accedwer al value para reiniciarlo
       _uiState.value= ContadorUiState()
    //        uiState.copy(contador = 0,
//            numMovimientos = 0
//            )
    }
}