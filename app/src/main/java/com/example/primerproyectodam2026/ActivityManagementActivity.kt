package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ActivityManagementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_management)

        val btnInscripcion =
            findViewById<Button>(R.id.btnInscripcion)

        val btnConsultar =
            findViewById<Button>(R.id.btnConsultar)

        btnInscripcion.setOnClickListener {

            val intent =
                Intent(this, RegisterActivityActivity::class.java)

            startActivity(intent)
        }

        btnConsultar.setOnClickListener {

            val intent =
                Intent(this, ConsultActivityActivity::class.java)

            startActivity(intent)
        }
    }
}