package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ConsultActivityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consult_activity)

        val btnVerDetalle =
            findViewById<Button>(R.id.btnVerDetalleActividad)

        btnVerDetalle.setOnClickListener {

            val intent =
                Intent(this, ActivityDetailActivity::class.java)

            startActivity(intent)
        }
    }
}