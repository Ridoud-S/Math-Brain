package com.example.practica1jaimeserrano.models

import Dificultad
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Partida(
    val puntaje: Int,
    val dificultad: Dificultad,
    val fecha: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
)