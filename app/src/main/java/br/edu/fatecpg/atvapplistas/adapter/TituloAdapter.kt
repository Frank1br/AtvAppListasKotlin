package br.edu.fatecpg.atvapplistas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.atvapplistas.R
import br.edu.fatecpg.atvapplistas.model.Titulo

class TituloAdapter(private val titulos: MutableList<Titulo>) :
    RecyclerView.Adapter<TituloAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewNome: TextView = itemView.findViewById(R.id.textView_nome)
        val textViewGenero: TextView = itemView.findViewById(R.id.textView_genero)
        val textViewTipo: TextView = itemView.findViewById(R.id.textView_tipo)
        val checkBoxAssistido: CheckBox = itemView.findViewById(R.id.checkBox_assistido)
        val editTextNota: EditText = itemView.findViewById(R.id.editText_nota)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_titulo, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val titulo = titulos[position]

        holder.textViewNome.text = titulo.nome
        holder.textViewGenero.text = titulo.genero
        holder.textViewTipo.text = titulo.tipo

        holder.checkBoxAssistido.setOnCheckedChangeListener(null)
        holder.checkBoxAssistido.isChecked = titulo.isAssistido

        if (titulo.isAssistido) {
            holder.editTextNota.visibility = View.VISIBLE
            holder.editTextNota.setText(titulo.nota.toString())
        } else {
            holder.editTextNota.visibility = View.GONE
        }

        holder.checkBoxAssistido.setOnCheckedChangeListener { _, isChecked ->
            titulos[position] = titulo.copy(isAssistido = isChecked)
            notifyItemChanged(position)
        }

        holder.editTextNota.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val notaTexto = holder.editTextNota.text.toString()
                val nota = notaTexto.toDoubleOrNull() ?: 0.0
                titulos[position] = titulos[position].copy(nota = nota)
            }
        }
    }

    override fun getItemCount(): Int {
        return titulos.size
    }
}