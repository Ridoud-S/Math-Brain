package com.example.practica1jaimeserrano.UI

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.practica1jaimeserrano.R
import com.example.practica1jaimeserrano.models.Partida
import Dificultad

class PartidaAdapter(private val partidas: List<Partida>) :
    RecyclerView.Adapter<PartidaAdapter.PartidaViewHolder>() {

    class PartidaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNivelIcon: TextView = view.findViewById(R.id.tvNivelIcon)
        val tvNivel: TextView     = view.findViewById(R.id.tvNivel)
        val tvFecha: TextView     = view.findViewById(R.id.tvFecha)
        val tvPuntaje: TextView   = view.findViewById(R.id.tvPuntaje)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PartidaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_partida, parent, false)
        return PartidaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PartidaViewHolder, position: Int) {
        val partida = partidas[position]

        when (partida.dificultad) {
            Dificultad.FACIL -> {
                holder.tvNivelIcon.text = "➕"
                holder.tvNivelIcon.setBackgroundResource(R.drawable.bg_nivel_facil)
                holder.tvNivel.text = "Fácil"
            }
            Dificultad.INTERMEDIO -> {
                holder.tvNivelIcon.text = "✖️"
                holder.tvNivelIcon.setBackgroundResource(R.drawable.bg_nivel_intermedio)
                holder.tvNivel.text = "Intermedio"
            }
            Dificultad.AVANZADO -> {
                holder.tvNivelIcon.text = "➗"
                holder.tvNivelIcon.setBackgroundResource(R.drawable.bg_nivel_avanzado)
                holder.tvNivel.text = "Avanzado"
            }
        }

        holder.tvPuntaje.text = partida.puntaje.toString()
        holder.tvFecha.text   = partida.fecha
    }

    override fun getItemCount() = partidas.size
}