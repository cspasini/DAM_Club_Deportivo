package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val btnCuota = findViewById<Button>(R.id.btnCuota)
        val btnActividad = findViewById<Button>(R.id.btnActividad)
        val btnDiario = findViewById<Button>(R.id.btnDiario)

        btnCuota.setOnClickListener {
            val intent = Intent(this, MembershipPaymentActivity::class.java)
            startActivity(intent)
        }

        btnActividad.setOnClickListener {
            val intent = Intent(this, ActivityPaymentActivity::class.java)
            startActivity(intent)
        }

        btnDiario.setOnClickListener {
            val intent = Intent(this, DailyPaymentActivity::class.java)
            startActivity(intent)
        }
    }
}