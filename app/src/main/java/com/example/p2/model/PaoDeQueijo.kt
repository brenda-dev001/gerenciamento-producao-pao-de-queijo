package com.example.p2.model

data class PaoDeQueijo(
    val id: String = "",
    val nome: String = "",
    val tipo: String = "",
    val aroma: Int = 0,
    val aparencia: Int = 0,
    val formato: Int = 0,
    val sabor : Int = 0,
    val preco: Double = 0.0,
    val fk_id_unidade: String = ""
)