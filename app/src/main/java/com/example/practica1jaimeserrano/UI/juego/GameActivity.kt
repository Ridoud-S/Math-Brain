package com.example.practica1jaimeserrano.UI.juego

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.practica1jaimeserrano.R
import com.example.practica1jaimeserrano.UI.HistorialActivity
import com.example.practica1jaimeserrano.viewmodel.HistorialViewModel
import com.example.practica1jaimeserrano.viewmodel.JuegoViewModel
import com.example.practica1jaimeserrano.models.GameSettings
import Dificultad

class GameActivity : AppCompatActivity() {

    private lateinit var viewModel: JuegoViewModel

    private lateinit var tvTiempo: TextView
    private lateinit var tvScore: TextView
    private lateinit var tvPregunta: TextView
    private lateinit var tvRacha: TextView
    private lateinit var progressTiempo: ProgressBar

    private lateinit var op1: TextView
    private lateinit var op2: TextView
    private lateinit var op3: TextView
    private lateinit var op4: TextView

    private var tiempoTotal = 60

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_juego)

        tvTiempo       = findViewById(R.id.tvTiempo)
        tvScore        = findViewById(R.id.tvScore)
        tvPregunta     = findViewById(R.id.tvPregunta)
        tvRacha        = findViewById(R.id.tvRacha)
        progressTiempo = findViewById(R.id.progressTiempo)

        op1 = findViewById(R.id.op1)
        op2 = findViewById(R.id.op2)
        op3 = findViewById(R.id.op3)
        op4 = findViewById(R.id.op4)

        val dificultadNombre = intent.getStringExtra("DIFICULTAD") ?: "FACIL"
        val dificultad = Dificultad.valueOf(dificultadNombre)

        tiempoTotal = GameSettings.tiempoJuego

        viewModel = ViewModelProvider(this)[JuegoViewModel::class.java]
        viewModel.iniciarJuego(dificultad)   // ← nombre correcto

        // Observers
        viewModel.operacion.observe(this) { op ->
            tvPregunta.text = op.pregunta
            val opts = op.opciones
            op1.text = opts[0].toString()
            op2.text = opts[1].toString()
            op3.text = opts[2].toString()
            op4.text = opts[3].toString()
        }

        viewModel.score.observe(this) { score ->
            tvScore.text = score.toString()
        }

        viewModel.tiempo.observe(this) { segundos ->
            tvTiempo.text = "$segundos s"

            val progreso = (segundos * 100) / tiempoTotal
            progressTiempo.progress = progreso

            if (segundos <= 10) {
                tvTiempo.setTextColor(android.graphics.Color.parseColor("#F09595"))
                progressTiempo.progressTintList =
                    android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.parseColor("#F09595")
                    )
            } else {
                tvTiempo.setTextColor(android.graphics.Color.parseColor("#5DCAA5"))
                progressTiempo.progressTintList =
                    android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.parseColor("#5DCAA5")
                    )
            }
        }

        viewModel.racha.observe(this) { racha ->
            if (racha >= 2) {
                tvRacha.text = "🔥 Racha: $racha"
                tvRacha.visibility = View.VISIBLE
            } else {
                tvRacha.visibility = View.INVISIBLE
            }
        }

        viewModel.juegoTerminado.observe(this) { terminado ->
            if (terminado) {
                val partida = viewModel.obtenerPartidaActual()
                HistorialViewModel.agregarPartida(partida)
                val intent = Intent(this, HistorialActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
                finish()
            }
        }

        val clickListener = View.OnClickListener { view ->
            val respuesta = (view as TextView).text.toString().toIntOrNull() ?: return@OnClickListener
            viewModel.verificarRespuesta(respuesta)   // ← nombre correcto
        }

        op1.setOnClickListener(clickListener)
        op2.setOnClickListener(clickListener)
        op3.setOnClickListener(clickListener)
        op4.setOnClickListener(clickListener)
    }
}