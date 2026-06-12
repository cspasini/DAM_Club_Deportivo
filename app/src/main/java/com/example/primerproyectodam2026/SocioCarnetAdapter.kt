package com.example.primerproyectodam2026

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SocioCarnetAdapter(
    private val lista: MutableList<Persona>
) : RecyclerView.Adapter<SocioCarnetAdapter.ViewHolder>() {
    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {

        val tvNombre: TextView =
            vista.findViewById<TextView>(R.id.tvNombre)

        val tvDni: TextView =
            vista.findViewById<TextView>(R.id.tvDni)

        val btnGenerarCarnet: Button =
            vista.findViewById<Button>(
                R.id.btnGenerarCarnet
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val vista = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_socio_carnet,
                parent,
                false
            )

        return ViewHolder(vista)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val socio = lista[position]

        holder.tvNombre.text =
            "${socio.nombre} ${socio.apellido}"

        holder.tvDni.text =
            "DNI: ${socio.dni}"

        holder.btnGenerarCarnet.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                MemberCardDetailActivity::class.java
            )

            intent.putExtra(
                "ID_PERSONA",
                socio.idPersona
            )

            holder.itemView.context
                .startActivity(intent)
        }
    }

}