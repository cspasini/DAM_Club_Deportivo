package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_activity)

        val spActividad =
            findViewById<Spinner>(R.id.spActividad)

        val spHorario =
            findViewById<Spinner>(R.id.spHorario)

        val btnInscribir =
            findViewById<Button>(R.id.btnInscribir)

        val actividades = arrayOf(
            "Seleccionar actividad",
            "Fútbol",
            "Natación",
            "Tenis",
            "Hockey"
        )

        val horarios = arrayOf(
            "Seleccionar horario",
            "08:00 hs",
            "10:00 hs",
            "18:00 hs",
            "20:00 hs"
        )

        val adapterActividades = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            actividades
        )

        val adapterHorarios = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            horarios
        )

        spActividad.adapter = adapterActividades
        spHorario.adapter = adapterHorarios

        btnInscribir.setOnClickListener {

            Toast.makeText(
                this,
                "Éxito inscripción exitosa",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}