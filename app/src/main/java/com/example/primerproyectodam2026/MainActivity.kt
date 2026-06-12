package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        /*val btnIrMenu = findViewById<Button>(R.id.btnIrMenu)
        btnIrMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        } */

        helper = SQLiteHelper(this)



        val etUsuario =
            findViewById<EditText>(
                R.id.etUsuario
            )

        val etPassword =
            findViewById<EditText>(
                R.id.etPassword
            )

        val btnIrMenu =
            findViewById<Button>(
                R.id.btnIrMenu
            )

        btnIrMenu.setOnClickListener {

            val usuario =
                etUsuario.text.toString().trim()

            val password =
                etPassword.text.toString().trim()

            if (
                usuario.isEmpty() ||
                password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Complete usuario y contraseña",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val usuarioLogueado =
                helper.obtenerUsuario(
                    usuario,
                    password
                )
            //Validacion
            if (usuarioLogueado != null) {

                val intent =
                    Intent(
                        this,
                        MenuActivity::class.java
                    )

                intent.putExtra(
                    "USERNAME",
                    usuarioLogueado.username
                )

                intent.putExtra(
                    "ROL",
                    usuarioLogueado.rol
                )

                startActivity(intent)

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Usuario o contraseña incorrectos",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}