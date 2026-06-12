package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class UserManagementActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_management)

        val btnRegistrarSocio =
            findViewById<Button>(R.id.btnRegistrarSocio)

        val btnRegistrarNoSocio =
            findViewById<Button>(R.id.btnRegistrarNoSocio)

        val btnRegistrarProfesor =
            findViewById<Button>(R.id.btnRegistrarProfesor)

        val btnGenerarCarnet =
            findViewById<Button>(R.id.btnGenerarCarnet)

        val btnListaSocios =
            findViewById<Button>(R.id.btnListaSocios)

        btnRegistrarSocio.setOnClickListener {
            val intent =
                Intent(this, RegisterMemberActivity::class.java)

            startActivity(intent)
        }

        btnRegistrarNoSocio.setOnClickListener {
            val intent =
                Intent(this, RegisterNonMemberActivity::class.java)

            startActivity(intent)
        }

        btnRegistrarProfesor.setOnClickListener {
            val intent =
                Intent(this, RegisterProfessorActivity::class.java)

            startActivity(intent)
        }

        btnGenerarCarnet.setOnClickListener {
            val intent =
                Intent(this, GenerateCardActivity::class.java)

            startActivity(intent)
        }

        btnListaSocios.setOnClickListener {

            val intent =
                Intent(
                    this,
                    SociosListActivity::class.java
                )

            startActivity(intent)
        }
    }
}