package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExpiredFeesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expired_fees)

        val btnCompartir =
            findViewById<Button>(R.id.btnCompartirCuotas)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargarCuotas)

        btnCompartir.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Listado de cuotas vencidas"
            )

            startActivity(
                Intent.createChooser(
                    intent,
                    "Compartir cuotas vencidas"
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