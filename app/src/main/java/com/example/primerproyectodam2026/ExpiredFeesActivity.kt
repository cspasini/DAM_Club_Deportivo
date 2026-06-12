package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExpiredFeesActivity : AppCompatActivity() {

    private lateinit var helper: SQLiteHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expired_fees)

        helper = SQLiteHelper(this)

        val rvCuotasVencidas =
            findViewById<RecyclerView>(
                R.id.rvCuotasVencidas
            )

        val btnCompartir =
            findViewById<Button>(R.id.btnCompartirCuotas)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargarCuotas)


        rvCuotasVencidas.layoutManager =
            LinearLayoutManager(this)

        val lista =
            helper.obtenerCuotasVencidas()

        Toast.makeText(
            this,
            "Cuotas encontradas: ${lista.size}",
            Toast.LENGTH_LONG
        ).show()

        rvCuotasVencidas.adapter =
            CuotaVencidaAdapter(lista)


        btnCompartir.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Listado de cuotas vencidas"
            )

            startActivity(
                Intent.createChooser(
                    intent,
                    "Compartir cuotas vencidas"
                )
            )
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