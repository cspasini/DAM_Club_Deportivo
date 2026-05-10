package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class ActivityPaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_activity_payment)

        val spActividad = findViewById<Spinner>(R.id.spActividad)
        val spMetodoPago = findViewById<Spinner>(R.id.spMetodoPago)

        val actividades = arrayOf(
            "Seleccione actividad",
            "Fútbol",
            "Natación",
            "Tenis"
        )

        val metodos = arrayOf(
            "Seleccione método de pago",
            "Efectivo",
            "Tarjeta"
        )

        val adapterActividades = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            actividades
        )

        val adapterMetodos = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            metodos
        )

        spActividad.adapter = adapterActividades
        spMetodoPago.adapter = adapterMetodos
    }
}