package com.example.primerproyectodam2026

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterMemberActivity : AppCompatActivity() {
    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_member)

        helper = SQLiteHelper(this)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellido = findViewById<EditText>(R.id.etApellido)
        val etDni = findViewById<EditText>(R.id.etDni)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val rgAptoFisico =
            findViewById<RadioGroup>(
                R.id.rgAptoFisico
            )
        val btnGuardar = findViewById<Button>(
            R.id.btnGuardarSocio
        )

        //Programar el boton Guardar Socio, con validaciones
        btnGuardar.setOnClickListener {
            val nombre =
                etNombre.text.toString().trim()

            val apellido =
                etApellido.text.toString().trim()

            val dni =
                etDni.text.toString().trim()

            val telefono =
                etTelefono.text.toString().trim()
            //Validacion de campos vacios
            if(nombre.isEmpty() ||
                apellido.isEmpty() ||
                dni.isEmpty() ||
                telefono.isEmpty()){
                Toast.makeText(this, "Complete todos los campos",
                    Toast.LENGTH_LONG).show()

                return@setOnClickListener
            }
            //Validacion DNI numerico
            if (!dni.all { it.isDigit() }){
                Toast.makeText(this, "El DNI debe contener solo números", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // Validación longitud DNI
            if (dni.length < 7 || dni.length > 8) {

                Toast.makeText(
                    this,
                    "DNI inválido",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            // Validación apto físico seleccionado
            if (rgAptoFisico.checkedRadioButtonId == -1) {

                Toast.makeText(
                    this,
                    "Seleccione si posee apto físico",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            // Validación DNI duplicado
            if (helper.existeDni(dni)) {

                Toast.makeText(
                    this,
                    "Ya existe una persona con ese DNI",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val aptoFisico =
                rgAptoFisico.checkedRadioButtonId ==
                        R.id.rbSi

            val resultado = helper.insertarPersona(
                nombre,
                apellido,
                dni,
                telefono,
                "SOCIO",
                aptoFisico
            )
            if(resultado != -1L){
                Toast.makeText(this, "Socio registrado", Toast.LENGTH_LONG).show()
                etNombre.text.clear()
                etApellido.text.clear()
                etDni.text.clear()
                etTelefono.text.clear()

                rgAptoFisico.clearCheck()
            }else {
                Toast.makeText(
                    this,
                    "Error al registrar",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}