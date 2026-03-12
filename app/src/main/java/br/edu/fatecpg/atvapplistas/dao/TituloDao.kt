package br.edu.fatecpg.atvapplistas.dao

import br.edu.fatecpg.atvapplistas.model.Titulo

interface TituloDao {
        fun inserir(titulo: Titulo)
        fun listar(): List<Titulo>
}