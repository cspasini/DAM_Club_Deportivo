package com.example.primerproyectodam2026

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button


class PersonaAdapter (
    private val lista: MutableList<Persona>,
    private val helper: SQLiteHelper
) : RecyclerView.Adapter<PersonaAdapter.ViewHolder>() {
    class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {

        val tvNombre: TextView =
            vista.findViewById(R.id.tvNombre)

        val tvDni: TextView =
            vista.findViewById(R.id.tvDni)

        val tvTelefono: TextView =
            vista.findViewById(R.id.tvTelefono)

        val btnEliminar: Button =
            vista.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val vista = LayoutInflater
            .from(parent.context)
            .inflate(
                R.layout.item_socio,
                parent,
                false
            )

        return ViewHolder(vista)
    }

    override fun getItemCount(): Int {
        return lista.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val persona = lista[position]

        holder.tvNombre.text =
            "${persona.nombre} ${persona.apellido}"

        holder.tvDni.text =
            "DNI: ${persona.dni}"

        holder.tvTelefono.text =
            "Tel: ${persona.telefono}"

        holder.btnEliminar.setOnClickListener {

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Eliminar socio")
                .setMessage(
                    "¿Desea eliminar a ${persona.nombre} ${persona.apellido}?"
                )

                .setPositiveButton("Eliminar") { _, _ ->

                    helper.eliminarPersona(
                        persona.idPersona
                    )

                    val posicion = holder.bindingAdapterPosition

                    if (posicion != RecyclerView.NO_POSITION) {

                        lista.removeAt(posicion)

                        notifyItemRemoved(posicion)
                    }
                }

                .setNegativeButton(
                    "Cancelar",
                    null
                )

                .show()
        }
    }
}

