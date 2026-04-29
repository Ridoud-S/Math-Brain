package com.example.practica1jaimeserrano.UI

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.practica1jaimeserrano.R
import com.example.practica1jaimeserrano.viewmodel.HistorialViewModel
import Dificultad

class HistorialActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        val partidas = HistorialViewModel.obtenerPartidas()

        // Promedios
        val tvGeneral    = findViewById<TextView>(R.id.tvPromedioGeneral)
        val tvFacil      = findViewById<TextView>(R.id.tvPromedioFacil)
        val tvIntermedio = findViewById<TextView>(R.id.tvPromedioIntermedio)
        val tvAvanzado   = findViewById<TextView>(R.id.tvPromedioAvanzado)

        if (partidas.isEmpty()) {
            tvGeneral.text    = "--"
            tvFacil.text      = "--"
            tvIntermedio.text = "--"
            tvAvanzado.text   = "--"
        } else {
            tvGeneral.text = String.format("%.1f", partidas.map { it.puntaje }.average())

            val faciles = partidas.filter { it.dificultad == Dificultad.FACIL }
            val intermedios = partidas.filter { it.dificultad == Dificultad.INTERMEDIO }
            val avanzados = partidas.filter { it.dificultad == Dificultad.AVANZADO }

            tvFacil.text      = if (faciles.isEmpty()) "--"
            else String.format("%.1f", faciles.map { it.puntaje }.average())

            tvIntermedio.text = if (intermedios.isEmpty()) "--"
            else String.format("%.1f", intermedios.map { it.puntaje }.average())

            tvAvanzado.text   = if (avanzados.isEmpty()) "--"
            else String.format("%.1f", avanzados.map { it.puntaje }.average())
        }

        // RecyclerView
        val recycler = findViewById<RecyclerView>(R.id.recyclerHistorial)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = PartidaAdapter(partidas.reversed())
    }
}