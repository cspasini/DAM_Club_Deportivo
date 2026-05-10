package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ReportManagementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report_management)

        val btnCuotas =
            findViewById<Button>(R.id.btnCuotasVencidas)

        val btnActividades =
            findViewById<Button>(R.id.btnActividadesDia)

        val btnProfesores =
            findViewById<Button>(R.id.btnProfesores)

        val btnReportes =
            findViewById<Button>(R.id.btnReportes)

        btnCuotas.setOnClickListener {

            startActivity(
                Intent(this, ExpiredFeesActivity::class.java)
            )
        }

        btnActividades.setOnClickListener {

            startActivity(
                Intent(this, TodayActivitiesActivity::class.java)
            )
        }

        btnProfesores.setOnClickListener {

            startActivity(
                Intent(this, ProfessorManagementActivity::class.java)
            )
        }

        btnReportes.setOnClickListener {

            startActivity(
                Intent(this, ReportsActivity::class.java)
            )
        }
    }
}