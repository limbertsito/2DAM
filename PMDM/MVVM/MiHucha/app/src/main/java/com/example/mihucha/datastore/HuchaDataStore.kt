package com.example.mihucha.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.mihucha.R
import com.example.mihucha.ui.CANTIDADES_INGRESO
import com.example.mihucha.ui.CANTIDAD_RETIRO
import com.example.mihucha.ui.HuchaUiState
import com.example.mihucha.ui.INGRESO_INICIAL
import com.example.mihucha.ui.OBJETIVOS_DISPONIBLES
import com.example.mihucha.ui.OBJETIVO_INICIAL
import com.example.mihucha.ui.SALDO_INICIAL
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "hucha"
)

class HuchaDataStore(context: Context) {
    private val dataStore =
        context.applicationContext.dataStore

    private val CLAVE_SALDO =
        intPreferencesKey(context.getString(R.string.saldo))

    private val CLAVE_OBJETIVO =
        intPreferencesKey(context.getString(R.string.objetivo))
    private val CLAVE_INGRESOS =
        intPreferencesKey(context.getString(R.string.ingresos))

    val datos: Flow<HuchaUiState> = dataStore.data.map { preferences ->
        HuchaUiState(
            saldo = preferences[CLAVE_INGRESOS] ?: SALDO_INICIAL,
            objetivo = preferences[CLAVE_OBJETIVO] ?: OBJETIVO_INICIAL,
            ingresos = (preferences[CLAVE_INGRESOS] ?: INGRESO_INICIAL)
        )
    }

    suspend fun ingresar(cantidad: Int) {
        if (cantidad !in CANTIDADES_INGRESO) {
            return

        }
        dataStore.edit { preferences ->
            val saldoActual = preferences[CLAVE_SALDO] ?: SALDO_INICIAL
            val ingresosActual = preferences[CLAVE_INGRESOS] ?: INGRESO_INICIAL
            preferences[CLAVE_SALDO] = saldoActual + cantidad
            preferences[CLAVE_INGRESOS] = ingresosActual + 1
        }
    }

    suspend fun retirar() {
        dataStore.edit { preferences ->
            val saldoActual =
                preferences[CLAVE_SALDO] ?: SALDO_INICIAL
            if (saldoActual >= CANTIDAD_RETIRO) {
                preferences[CLAVE_SALDO] = saldoActual - CANTIDAD_RETIRO
            }
        }
    }

    suspend fun cambiarObjetivo(objetivo: Int) {
        if (objetivo in OBJETIVOS_DISPONIBLES) {
            dataStore.edit { preferences ->
                preferences[CLAVE_OBJETIVO] = objetivo
            }
        }
    }

    suspend fun vaciarHucha() {
        dataStore.edit { preferences ->
            preferences[CLAVE_SALDO] = SALDO_INICIAL
            preferences[CLAVE_INGRESOS] = INGRESO_INICIAL
        }
    }


}