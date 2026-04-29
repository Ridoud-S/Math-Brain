package com.example.practica1jaimeserrano.logic

import Dificultad
import com.example.practica1jaimeserrano.models.Operacion

object GeneradorOperaciones {
    fun  generarOperacion(dificultad: Dificultad): Operacion {
        val random = kotlin.random.Random

        val a = random.nextInt(dificultad.min, dificultad.max + 1)
        val b = random.nextInt(dificultad.min, dificultad.max + 1)
        val op = dificultad.operadores.random()

        val resultado = when (op) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> {
                val divisor = if (b == 0) 1 else b
                a / divisor
            }
            else -> 0
        }

        val pregunta = "$a $op $b"
        val opciones = generarOpciones(resultado)

        return Operacion(pregunta, resultado, opciones)
    }

    private fun generarOpciones(correcta: Int): List<Int> {
        val opciones = mutableSetOf<Int>()
        val random = kotlin.random.Random

        opciones.add(correcta)

        while (opciones.size < 4) {
            val fake = correcta + random.nextInt(-10, 10)
            opciones.add(fake)
        }

        return opciones.shuffled()
    }


}