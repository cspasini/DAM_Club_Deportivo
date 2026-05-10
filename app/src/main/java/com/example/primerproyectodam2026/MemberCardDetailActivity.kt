package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MemberCardDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_member_card_detail)

        val btnCompartir =
            findViewById<Button>(R.id.btnCompartir)

        val btnDescargar =
            findViewById<Button>(R.id.btnDescargar)

        btnCompartir.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Carnet de socio - Club Deportivo"
            )

            startActivity(
                Intent.createChooser(intent, "Compartir carnet")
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