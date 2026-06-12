package com.example.primerproyectodam2026

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SociosListActivity: AppCompatActivity() {
    private lateinit var helper: SQLiteHelper
    private lateinit var rvSocios: RecyclerView

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_socio_list
        )

        helper = SQLiteHelper(this)

        rvSocios =
            findViewById(R.id.rvSocios)

        rvSocios.layoutManager =
            LinearLayoutManager(this)

        val lista =
            helper.obtenerSocios()

        rvSocios.adapter =
            PersonaAdapter(lista, helper)
    }
}