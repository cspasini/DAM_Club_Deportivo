package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val btnConCupo =
            findViewById<Button>(R.id.btnConCupo)

        val btnCompartir =
            findViewById<Button>(R.id.btnCompartirActividad)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargarActividad)

        btnConCupo.setOnClickListener {

            Toast.makeText(
                this,
                "Actividad con cupo disponible",
                Toast.LENGTH_LONG
            ).show()
        }

        btnCompartir.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Actividad disponible en Club Deportivo"
            )

            startActivity(
                Intent.createChooser(
                    intent,
                    "Compartir actividad"
                )
            )
        }

        btnDescargar.setOnClickListener {

            Toast.makeText(
                this,
                "Éxito descarga completa",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}