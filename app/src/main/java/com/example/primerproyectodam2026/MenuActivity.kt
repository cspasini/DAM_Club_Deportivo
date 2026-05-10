package com.example.primerproyectodam2026

import android.os.Bundle
import android.content.Intent
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val cardUsuarios = findViewById<LinearLayout>(R.id.cardUsuarios)
        val cardPagos = findViewById<LinearLayout>(R.id.cardPagos)
        val cardActividades =
            findViewById<LinearLayout>(R.id.cardActividades)
        val cardReportes =
            findViewById<LinearLayout>(R.id.cardReportes)

        cardUsuarios.setOnClickListener {

            Toast.makeText(this, "Entrando a Usuarios", Toast.LENGTH_SHORT)
                .show()

            val intent = Intent(this, UserManagementActivity::class.java)
            startActivity(intent)
        }
        cardPagos.setOnClickListener {

            Toast.makeText(this, "Entrando a Pagos", Toast.LENGTH_SHORT)
                .show()

            val intent = Intent(this, PaymentActivity::class.java)
            startActivity(intent)
        }
        cardActividades.setOnClickListener {

            val intent =
                Intent(this, ActivityManagementActivity::class.java)

            startActivity(intent)
            cardReportes.setOnClickListener {

                val intent =
                    Intent(this, ReportManagementActivity::class.java)

                startActivity(intent)
            }
        }
    }
}