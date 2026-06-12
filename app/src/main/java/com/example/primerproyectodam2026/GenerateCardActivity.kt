package com.example.primerproyectodam2026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GenerateCardActivity : AppCompatActivity() {
    private lateinit var helper: SQLiteHelper
    private lateinit var adapter: SocioCarnetAdapter

    private var listaSocios = mutableListOf<Persona>()

    private var listaFiltrada = mutableListOf<Persona>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_generate_card)


        helper = SQLiteHelper(this)

        val rvSocios =
            findViewById<RecyclerView>(
                R.id.rvSocios
            )

        val svBuscarSocio = findViewById<SearchView>(
            R.id.svBuscarSocio
        )

        // Cargar socios
        listaSocios = helper.obtenerSocios()
        listaFiltrada = listaSocios.toMutableList()

        adapter = SocioCarnetAdapter(listaFiltrada)

        rvSocios.layoutManager =
            LinearLayoutManager(this)

        rvSocios.adapter =
            adapter

        // Configurar la Busqueda
        svBuscarSocio.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(
                    query: String?
                ): Boolean {
                    return false
                }

                override fun onQueryTextChange(
                    newText: String?
                ): Boolean {

                    filtrarSocios(
                        newText ?: ""
                    )

                    return true
                }
            }
        )
    }

    //Metodo de filtro Socios
    private fun filtrarSocios(
        texto: String
    ) {

        listaFiltrada.clear()

        listaFiltrada.addAll(

            listaSocios.filter {

                it.nombre.contains(
                    texto,
                    ignoreCase = true
                )

                        ||

                        it.apellido.contains(
                            texto,
                            ignoreCase = true
                        )

                        ||

                        it.dni.contains(
                            texto
                        )
            }
        )

        adapter.notifyDataSetChanged()
    }
}