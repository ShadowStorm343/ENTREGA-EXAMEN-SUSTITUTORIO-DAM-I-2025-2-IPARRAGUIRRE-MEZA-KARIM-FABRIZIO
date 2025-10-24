package com.example.meditrack.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.meditrack.DetallePacienteActivity
import com.example.meditrack.R
import com.example.meditrack.data.PacienteDBHelper
import com.example.meditrack.entity.Paciente

class PacienteAdapter(
    private val lista: MutableList<Paciente>,private val dbHelper: PacienteDBHelper) :
    RecyclerView.Adapter<PacienteAdapter.PacienteViewHolder>() {

    class PacienteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvEdad: TextView = itemView.findViewById(R.id.tvEdad)
        val tvPresion: TextView = itemView.findViewById(R.id.tvPresion)
        val tvFechaHora: TextView = itemView.findViewById(R.id.tvFechaHora)
        val tvComentarios: TextView = itemView.findViewById(R.id.tvComentarios)
        val btnEliminar: Button = itemView.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PacienteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_paciente, parent, false)
        return PacienteViewHolder(view)
    }

    override fun onBindViewHolder(holder: PacienteViewHolder, position: Int) {
        val paciente = lista[position]
        holder.tvNombre.text = "Paciente: ${paciente.nombre}"
        holder.tvEdad.text = "Edad: ${paciente.edad} años - Altura: ${paciente.altura} m"
        holder.tvPresion.text = "Presión: ${paciente.presion}"
        holder.tvFechaHora.text = "Registro: ${paciente.fecha} ${paciente.hora}"
        holder.tvComentarios.text = "Comentarios: ${paciente.comentarios}"

        holder.itemView.setOnLongClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetallePacienteActivity::class.java).apply {
                putExtra("nombre", paciente.nombre)
                putExtra("edad", paciente.edad)
                putExtra("peso",paciente.peso)
                putExtra("altura", paciente.altura)
                putExtra("presion", paciente.presion)
                putExtra("comentarios", paciente.comentarios)
                putExtra("fecha", paciente.fecha)
                putExtra("hora", paciente.hora)
            }
            context.startActivity(intent)
            true
        }

        holder.btnEliminar.setOnClickListener {
            val paciente = lista[position]
            val context = holder.itemView.context

            val eliminado = dbHelper.eliminarPaciente(paciente.id)

            if (eliminado > 0) {
                lista.removeAt(position)
                notifyItemRemoved(position)
                Toast.makeText(context, "Paciente eliminado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = lista.size
}