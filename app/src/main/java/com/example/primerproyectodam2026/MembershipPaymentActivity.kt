package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MembershipPaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_membership_payment)

        val spMetodoPago = findViewById<Spinner>(R.id.spMetodoPago)

        val metodos = arrayOf(
            "Seleccione método de pago",
            "Efectivo",
            "Tarjeta"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            metodos
        )

        spMetodoPago.adapter = adapter
    }
}