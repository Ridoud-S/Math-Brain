package com.example.practica1jaimeserrano.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.os.CountDownTimer
import com.example.practica1jaimeserrano.logic.GeneradorOperaciones
import Dificultad
import com.example.practica1jaimeserrano.models.GameSettings
import com.example.practica1jaimeserrano.models.Operacion
import com.example.practica1jaimeserrano.models.Partida

class JuegoViewModel : ViewModel() {

    private val _operacion = MutableLiveData<Operacion>()
    val operacion: LiveData<Operacion> = _operacion

    private val _score = MutableLiveData(0)
    val score: LiveData<Int> = _score

    private val _tiempo = MutableLiveData(60)
    val tiempo: LiveData<Int> = _tiempo

    private val _juegoTerminado = MutableLiveData(false)
    val juegoTerminado: LiveData<Boolean> = _juegoTerminado

    // Racha de respuestas correctas consecutivas
    private val _racha = MutableLiveData(0)
    val racha: LiveData<Int> = _racha

    private var dificultad: Dificultad = Dificultad.FACIL
    private var timer: CountDownTimer? = null

    fun iniciarJuego(dif: Dificultad) {
        dificultad = dif
        _score.value = 0
        _racha.value = 0
        _juegoTerminado.value = false
        iniciarTimer()
        nuevaOperacion()
    }

    fun nuevaOperacion() {
        _operacion.value = GeneradorOperaciones.generarOperacion(dificultad)
    }

    fun verificarRespuesta(respuesta: Int) {
        if (respuesta == _operacion.value?.respuestaCorrecta) {
            _score.value = (_score.value ?: 0) + 1
            _racha.value = (_racha.value ?: 0) + 1
        } else {
            _racha.value = 0  // se rompe la racha al fallar
        }
        nuevaOperacion()
    }

    fun obtenerPartidaActual(): Partida {
        return Partida(
            puntaje = _score.value ?: 0,
            dificultad = dificultad
        )
    }

    private fun iniciarTimer() {
        timer?.cancel()
        val duracionMs = GameSettings.tiempoJuego * 1000L

        timer = object : CountDownTimer(duracionMs, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                _tiempo.value = (millisUntilFinished / 1000).toInt()
            }
            override fun onFinish() {
                _tiempo.value = 0
                _juegoTerminado.value = true
            }
        }.start()
    }

    override fun onCleared() {
        super.onCleared()
        timer?.cancel()
    }
}