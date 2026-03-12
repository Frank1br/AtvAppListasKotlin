package br.edu.fatecpg.atvapplistas.model

data class Titulo(
    var nome: String = "",
    var genero: String = "",
    var tipo: String = "",
    var isAssistido: Boolean = false,
    var nota: Double = 0.0
)
