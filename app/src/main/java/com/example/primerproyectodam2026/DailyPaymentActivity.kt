package com.example.primerproyectodam2026


import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DailyPaymentActivity : AppCompatActivity() {

    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daily_payment)

        helper = SQLiteHelper(this)

        val etDni =
            findViewById<EditText>(R.id.etDni)

        val etMonto =
            findViewById<EditText>(R.id.etMonto)

        val spMetodoPago =
            findViewById<Spinner>(R.id.spMetodoPago)

        val btnPagar =
            findViewById<Button>(R.id.btnPagar)

        val btnCancelar =
            findViewById<Button>(R.id.btnCancelar)

        // Spinner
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


        btnPagar.setOnClickListener {

            val dni =
                etDni.text.toString().trim()

            val montoTexto =
                etMonto.text.toString().trim()

            if (
                dni.isEmpty() ||
                montoTexto.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Complete todos los campos",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val metodoPago =
                spMetodoPago.selectedItem.toString()

            if (
                metodoPago ==
                "Seleccione método de pago"
            ) {

                Toast.makeText(
                    this,
                    "Seleccione un método de pago",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val persona =
                helper.obtenerPersonaPorDni(dni)

            if (persona == null) {

                Toast.makeText(
                    this,
                    "Persona no encontrada",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            if (persona.tipo != "NOSOCIO") {

                Toast.makeText(
                    this,
                    "La persona no es un no socio",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val importe =
                montoTexto.toDouble()

            val fechaPago =
                SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                ).format(Date())

            val resultado =
                helper.registrarPagoDiario(
                    persona.idPersona,
                    fechaPago,
                    metodoPago,
                    importe
                )

            if (resultado != -1L) {

                Toast.makeText(
                    this,
                    "Pago registrado correctamente",
                    Toast.LENGTH_LONG
                ).show()

                etDni.text.clear()
                etMonto.text.clear()
                spMetodoPago.setSelection(0)

            } else {

                Toast.makeText(
                    this,
                    "Error al registrar pago",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        btnCancelar.setOnClickListener {
            finish()
        }
    }

}