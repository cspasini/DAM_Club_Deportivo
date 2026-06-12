package com.example.primerproyectodam2026

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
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

        val helper = SQLiteHelper(this)
        helper.writableDatabase

        val tvNombreUsuario =
            findViewById<TextView>(
                R.id.tvNombreUsuario
            )

        val tvRolUsuario =
            findViewById<TextView>(
                R.id.tvRolUsuario
            )
        val username =
            intent.getStringExtra(
                "USERNAME"
            )

        val rol =
            intent.getStringExtra(
                "ROL"
            )

        tvNombreUsuario.text =
            username ?: "Usuario"

        tvRolUsuario.text =
            rol ?: "Sin rol"


        val cardUsuarios = findViewById<LinearLayout>(R.id.cardUsuarios)
        val cardPagos = findViewById<LinearLayout>(R.id.cardPagos)
        val cardActividades =
            findViewById<LinearLayout>(R.id.cardActividades)
        val cardReportes =
            findViewById<LinearLayout>(R.id.cardReportes)


        val btnCerrarSesion =
            findViewById<Button>(
                R.id.btnCerrarSesion
            )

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

            startActivity(
                Intent(
                    this,
                    ActivityManagementActivity::class.java
                )
            )
        }

        cardReportes.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ReportManagementActivity::class.java
                )
            )
        }

        btnCerrarSesion.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage(
                    "¿Desea cerrar la sesión actual?"
                )

                .setPositiveButton(
                    "Sí"
                ) { _, _ ->

                    val intent =
                        Intent(
                            this,
                            MainActivity::class.java
                        )

                    intent.flags =
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)

                    finish()
                }

                .setNegativeButton(
                    "No",
                    null
                )

                .show()
        }

    }
}