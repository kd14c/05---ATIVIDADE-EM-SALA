package com.example.desafiodesenvolvimentomobile.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.desafiodesenvolvimentomobile.R
import com.example.desafiodesenvolvimentomobile.adapter.DestinoAdapter
import com.example.desafiodesenvolvimentomobile.model.BancoDados

class ListaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val recycler = findViewById<RecyclerView>(R.id.recyclerDestinos)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = DestinoAdapter(BancoDados.listaDestinos)
    }
}