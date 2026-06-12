package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterNonMemberActivity : AppCompatActivity() {

    lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_non_member)

        helper = SQLiteHelper(this)

        val etNombre =
            findViewById<EditText>(R.id.etNombre)

        val etApellido =
            findViewById<EditText>(R.id.etApellido)

        val etDni =
            findViewById<EditText>(R.id.etDni)

        val etTelefono =
            findViewById<EditText>(R.id.etTelefono)

        val rbSi =
            findViewById<RadioButton>(R.id.rbSi)

        val btnGuardar =
            findViewById<Button>(R.id.btnGuardar)

        val btnCancelar =
            findViewById<Button>(R.id.btnCancelar)

        btnGuardar.setOnClickListener {

            val nombre =
                etNombre.text.toString().trim()

            val apellido =
                etApellido.text.toString().trim()

            val dni =
                etDni.text.toString().trim()

            val telefono =
                etTelefono.text.toString().trim()

            val aptoFisico =
                rbSi.isChecked

            if (
                nombre.isEmpty() ||
                apellido.isEmpty() ||
                dni.isEmpty() ||
                telefono.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Complete todos los campos",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val resultado =
                helper.insertarPersona(
                    nombre,
                    apellido,
                    dni,
                    telefono,
                    "NOSOCIO",
                    aptoFisico
                )

            if (resultado != -1L) {

                Toast.makeText(
                    this,
                    "No socio registrado",
                    Toast.LENGTH_LONG
                ).show()

                etNombre.text.clear()
                etApellido.text.clear()
                etDni.text.clear()
                etTelefono.text.clear()

            } else {

                Toast.makeText(
                    this,
                    "Error al registrar",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        btnCancelar.setOnClickListener {
            finish()
        }
    }

}