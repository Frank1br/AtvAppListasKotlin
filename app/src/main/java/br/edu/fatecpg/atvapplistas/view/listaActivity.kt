package br.edu.fatecpg.atvapplistas.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.atvapplistas.R
import br.edu.fatecpg.atvapplistas.adapter.TituloAdapter
import br.edu.fatecpg.atvapplistas.dao.TituloDaoImpl

class ListaActivity : AppCompatActivity() {

    private val dao = TituloDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView_titulos)
        val titulos = dao.listar().toMutableList()

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = TituloAdapter(titulos)
    }
}