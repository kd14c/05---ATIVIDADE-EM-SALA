package com.example.desafiodesenvolvimentomobile.adapter

import android.content.Intent
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.desafiodesenvolvimentomobile.R
import com.example.desafiodesenvolvimentomobile.model.Destino
import com.example.desafiodesenvolvimentomobile.view.WebViewActivity

class DestinoAdapter(private val lista: MutableList<Destino>) :
    RecyclerView.Adapter<DestinoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNome: TextView = view.findViewById(R.id.tvNome)
        val tvLocal: TextView = view.findViewById(R.id.tvLocal)
        val btnExplorar: Button = view.findViewById(R.id.btnExplorar)
        val btnExcluir: Button = view.findViewById(R.id.btnExcluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destino, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val destino = lista[position]

        holder.tvNome.text = destino.nome
        holder.tvLocal.text = destino.local

        holder.btnExplorar.setOnClickListener {
            val intent = Intent(holder.itemView.context, WebViewActivity::class.java)
            intent.putExtra("url", destino.url)
            holder.itemView.context.startActivity(intent)
        }

        holder.btnExcluir.setOnClickListener {
            lista.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    override fun getItemCount() = lista.size
}