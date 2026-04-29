package com.example.practica1jaimeserrano.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import Dificultad
import com.example.practica1jaimeserrano.models.Partida

class HistorialViewModel : ViewModel() {

    // Lista compartida (en memoria, volátil por sesión)
    companion object {
        private val _partidas = mutableListOf<Partida>()

        fun agregarPartida(partida: Partida) {
            _partidas.add(partida)
        }

        fun obtenerPartidas(): List<Partida> = _partidas.toList()
    }

    private val _partidas = MutableLiveData<List<Partida>>(HistorialViewModel.obtenerPartidas())
    val partidas: LiveData<List<Partida>> = _partidas

    fun recargar() {
        _partidas.value = HistorialViewModel.obtenerPartidas()
    }

    fun promedioGeneral(): Double {
        val lista = HistorialViewModel.obtenerPartidas()
        return if (lista.isEmpty()) 0.0 else lista.map { it.puntaje }.average()
    }

    fun promedioPorNivel(dificultad: Dificultad): Double {
        val lista = HistorialViewModel.obtenerPartidas().filter { it.dificultad == dificultad }
        return if (lista.isEmpty()) 0.0 else lista.map { it.puntaje }.average()
    }
}