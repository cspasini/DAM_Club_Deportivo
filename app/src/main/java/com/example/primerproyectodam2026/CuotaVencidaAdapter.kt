package com.example.primerproyectodam2026

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CuotaVencidaAdapter(

    private val lista: MutableList<CuotaVencida>,

) : RecyclerView.Adapter<CuotaVencidaAdapter.ViewHolder>() {

    class ViewHolder(
        vista: View
    ) : RecyclerView.ViewHolder(vista) {

        val tvNombre: TextView =
            vista.findViewById(R.id.tvNombre)

        val tvDni: TextView =
            vista.findViewById(R.id.tvDni)

        val tvFechaVencimiento: TextView =
            vista.findViewById(R.id.tvFechaVencimiento)

        val tvMonto: TextView =
            vista.findViewById(R.id.tvMonto)

        val btnPagar =
            vista.findViewById<Button>(
                R.id.btnPagar
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val vista =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_cuota_vencida,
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

        val cuota = lista[position]

        holder.tvNombre.text =
            "${cuota.nombre} ${cuota.apellido}"

        holder.tvDni.text =
            "DNI: ${cuota.dni}"

        holder.tvFechaVencimiento.text =
            "Vence: ${cuota.fechaVencimiento}"

        holder.tvMonto.text =
            "Monto: $${cuota.monto}"


        holder.btnPagar.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                MembershipPaymentActivity::class.java
            )

            intent.putExtra(
                "ID_CUOTA",
                cuota.idCuota
            )

            intent.putExtra(
                "DNI",
                cuota.dni
            )

            holder.itemView.context.startActivity(
                intent
            )
        }

    }
}
