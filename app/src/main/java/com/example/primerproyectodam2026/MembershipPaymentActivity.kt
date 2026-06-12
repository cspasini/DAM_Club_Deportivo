package com.example.primerproyectodam2026

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MembershipPaymentActivity : AppCompatActivity() {

    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_membership_payment)

        helper = SQLiteHelper(this)


        val dniRecibido =
            intent.getStringExtra(
                "DNI"
            )

        val etDni =
            findViewById<EditText>(R.id.etDni)
        if (dniRecibido != null) {

            etDni.setText(dniRecibido)

        }

        val etMonto =
            findViewById<EditText>(R.id.etMonto)

        val spMetodoPago =
            findViewById<Spinner>(R.id.spMetodoPago)

        val spCantidadCuotas =
            findViewById<Spinner>(R.id.spCantidadCuotas)

        val btnPagar =
            findViewById<Button>(R.id.btnPagar)

        val btnCancelar =
            findViewById<Button>(R.id.btnCancelar)



        //val spMetodoPago = findViewById<Spinner>(R.id.spMetodoPago)

        //Spinner metodo de pago
        val metodos = arrayOf(
            "Seleccione método de pago",
            "Efectivo",
            "Tarjeta"
        )

        val adapterMetodo = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            metodos
        )

        spMetodoPago.adapter = adapterMetodo

        //Spinner cantidad de cuotas
        val cuotas = arrayOf(
            "Seleccione cantidad cuotas",
            "1 cuota",
            "3 cuotas",
            "6 cuotas"
        )

        val adapterCuotas = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            cuotas
        )

        spCantidadCuotas.adapter = adapterCuotas

        //Ocultar inicialmente
        spCantidadCuotas.visibility = View.GONE

        //Mostrar cuando se elige 'Tarjeta'
        spMetodoPago.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (
                        spMetodoPago.selectedItem.toString()
                        == "Tarjeta"
                    ) {
                        spCantidadCuotas.visibility =
                            View.VISIBLE
                    } else {
                        spCantidadCuotas.visibility =
                            View.GONE
                    }
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {
                }
            }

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

            if (
                metodoPago == "Tarjeta"
                &&
                spCantidadCuotas.selectedItemPosition == 0
            ) {

                Toast.makeText(
                    this,
                    "Seleccione cantidad de cuotas",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val cantidadCuotas =
                when (
                    spCantidadCuotas.selectedItem.toString()
                ) {
                    "1 cuota" -> 1
                    "3 cuotas" -> 3
                    "6 cuotas" -> 6
                    else -> 1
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

            if (persona.tipo != "SOCIO") {

                Toast.makeText(
                    this,
                    "La persona no es socio",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val monto = montoTexto.toDoubleOrNull()
            if (monto == null) {

                Toast.makeText(
                    this,
                    "Monto inválido",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            val calendar = Calendar.getInstance()

            calendar.add(Calendar.MONTH, 1)

            val fechaVencimiento =
                SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                ).format(calendar.time)


            val idCuota =
                intent.getIntExtra(
                    "ID_CUOTA",
                    -1
                )

            val resultado =

                helper.registrarCuota(
                    persona.idPersona,
                    monto,
                    fechaVencimiento,
                    metodoPago,
                    cantidadCuotas
                )

            if (resultado != -1L) {
                if (idCuota != -1) {

                    helper.pagarCuota(idCuota)

                }

                Toast.makeText(
                    this,
                    "Pago registrado correctamente",
                    Toast.LENGTH_LONG
                ).show()

                etDni.text.clear()
                etMonto.text.clear()

                spMetodoPago.setSelection(0)
                spCantidadCuotas.setSelection(0)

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
