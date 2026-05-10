package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class RegisterProfessorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_professor)

        val spActividad = findViewById<Spinner>(R.id.spActividad)

        val actividades = arrayOf(
            "Seleccione actividad",
            "Fútbol",
            "Natación",
            "Tenis",
            "Hockey"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            actividades
        )

        spActividad.adapter = adapter
    }
}