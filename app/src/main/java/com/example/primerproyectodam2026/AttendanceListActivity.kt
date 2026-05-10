package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AttendanceListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_attendance_list)

        val btnCompartir =
            findViewById<Button>(R.id.btnCompartirLista)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargarLista)

        btnCompartir.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Lista de asistencia - Club Deportivo"
            )

            startActivity(
                Intent.createChooser(
                    intent,
                    "Compartir lista"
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