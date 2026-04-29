package com.example.practica1jaimeserrano.UI

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practica1jaimeserrano.R
import com.example.practica1jaimeserrano.UI.juego.GameActivity
import Dificultad

class MainActivity : AppCompatActivity() {

    private lateinit var btnFacil: View
    private lateinit var btnIntermedio: View
    private lateinit var btnAvanzado: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        btnFacil      = findViewById(R.id.btnFacil)
        btnIntermedio = findViewById(R.id.btnIntermedio)
        btnAvanzado   = findViewById(R.id.btnAvanzado)
        val btnHistorial = findViewById<View>(R.id.btnHistorial)

        btnHistorial.setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
        }

        btnFacil.setOnClickListener      { iniciarJuego(Dificultad.FACIL) }
        btnIntermedio.setOnClickListener { iniciarJuego(Dificultad.INTERMEDIO) }
        btnAvanzado.setOnClickListener   { iniciarJuego(Dificultad.AVANZADO) }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun iniciarJuego(dificultad: Dificultad) {
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra("DIFICULTAD", dificultad.name)
        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_historial -> {
                startActivity(Intent(this, HistorialActivity::class.java))
                true
            }
            R.id.menu_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            R.id.menu_salir -> {
                finishAffinity()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }

    }


}