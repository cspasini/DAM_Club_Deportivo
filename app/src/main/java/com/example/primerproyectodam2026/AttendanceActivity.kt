package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AttendanceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_attendance)

        val spFecha =
            findViewById<Spinner>(R.id.spFecha)

        val btnRegistrar =
            findViewById<Button>(R.id.btnRegistrarAsistencia)

        val fechas = arrayOf(
            "Seleccionar fecha",
            "01/05/2026",
            "02/05/2026",
            "03/05/2026"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            fechas
        )

        spFecha.adapter = adapter

        btnRegistrar.setOnClickListener {

            Toast.makeText(
                this,
                "Éxito asistencia registrada correctamente",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}