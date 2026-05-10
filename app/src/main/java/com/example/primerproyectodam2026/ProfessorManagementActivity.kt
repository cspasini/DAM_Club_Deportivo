package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProfessorManagementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_professor_management)

        val btnAsistencia =
            findViewById<Button>(R.id.btnAsistencia)

        val btnLista =
            findViewById<Button>(R.id.btnListaAsistencia)

        btnAsistencia.setOnClickListener {

            startActivity(
                Intent(this, AttendanceActivity::class.java)
            )
        }

        btnLista.setOnClickListener {

            startActivity(
                Intent(this, AttendanceListActivity::class.java)
            )
        }
    }
}