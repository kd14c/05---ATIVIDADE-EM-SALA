package com.example.desafiodesenvolvimentomobile.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.desafiodesenvolvimentomobile.R
import com.example.desafiodesenvolvimentomobile.model.BancoDados
import com.example.desafiodesenvolvimentomobile.model.Destino

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val etNome = findViewById<EditText>(R.id.etNome)
        val etLocal = findViewById<EditText>(R.id.etLocal)
        val etUrl = findViewById<EditText>(R.id.etUrl)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
        val linkLista = findViewById<TextView>(R.id.linkLista)

        btnSalvar.setOnClickListener {
            val nome = etNome.text.toString()
            val local = etLocal.text.toString()
            val url = etUrl.text.toString()

            if (nome.isNotEmpty() && local.isNotEmpty() && url.isNotEmpty()) {

                val destino = Destino(nome, local, url)
                BancoDados.listaDestinos.add(destino)

                Toast.makeText(this, "Destino salvo!", Toast.LENGTH_SHORT).show()

                etNome.text.clear()
                etLocal.text.clear()
                etUrl.text.clear()

            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }

        linkLista.setOnClickListener {
            startActivity(Intent(this, ListaActivity::class.java))
        }
    }
}