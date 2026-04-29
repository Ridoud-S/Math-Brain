package com.example.practica1jaimeserrano.UI

import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.practica1jaimeserrano.R
import com.example.practica1jaimeserrano.models.GameSettings

class SettingsActivity : AppCompatActivity() {

    private lateinit var seekBarTiempo: SeekBar
    private lateinit var tvTiempoActual: TextView
    private lateinit var btnGuardar: TextView

    private val opciones = listOf(30, 60, 90, 120)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        seekBarTiempo = findViewById(R.id.seekBarTiempo)
        tvTiempoActual = findViewById(R.id.tvTiempoActual)
        btnGuardar = findViewById(R.id.btnGuardarSettings)

        // Posicionar el SeekBar en el valor actual de GameSettings
        val indiceActual = opciones.indexOf(GameSettings.tiempoJuego)
        seekBarTiempo.progress = if (indiceActual >= 0) indiceActual else 1

        tvTiempoActual.text = "${GameSettings.tiempoJuego} s"

        seekBarTiempo.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvTiempoActual.text = "${opciones[progress]} s"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnGuardar.setOnClickListener {
            GameSettings.tiempoJuego = opciones[seekBarTiempo.progress]
            finish()
        }
    }
}