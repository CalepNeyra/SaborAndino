package com.example.restauranteandino.model

data class Plato(
    val id: Int,
    val nombre: String,
    val descripcionCorta: String,
    val descripcionCompleta: String,
    val precio: Double,
    val categoria: String,
    val imagen: Int
)