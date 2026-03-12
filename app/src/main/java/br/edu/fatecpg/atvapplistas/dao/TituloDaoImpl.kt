package br.edu.fatecpg.atvapplistas.dao

import br.edu.fatecpg.atvapplistas.model.Titulo

class TituloDaoImpl : TituloDao {
    companion object {
        private val titulos = mutableListOf<Titulo>()

    }
    override fun inserir(titulo: Titulo) {
        titulos.add(titulo)
    }

    override fun listar(): List<Titulo> {
        return titulos.toList()
    }
}