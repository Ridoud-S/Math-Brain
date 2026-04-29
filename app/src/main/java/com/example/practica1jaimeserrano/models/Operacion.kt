package com.example.practica1jaimeserrano.models

data class Operacion(
    val pregunta: String,
    val respuestaCorrecta : Int,
    val opciones: List<Int>
)
