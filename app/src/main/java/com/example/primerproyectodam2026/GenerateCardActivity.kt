package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GenerateCardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_generate_card)

        val btnVerDetalle =
            findViewById<Button>(R.id.btnVerDetalle)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargar)

        btnVerDetalle.setOnClickListener {

            val intent =
                Intent(this, MemberCardDetailActivity::class.java)

            startActivity(intent)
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