package com.example.restauranteandino.data

import com.example.restauranteandino.R
import com.example.restauranteandino.model.Plato

object PlatoData {

    val platos = listOf(
        Plato(
            id = 1,
            nombre = "Lomo Saltado",
            descripcionCorta = "Clásico plato peruano con carne y papas.",
            descripcionCompleta = "Delicioso lomo saltado preparado con carne, cebolla, tomate, papas fritas y arroz blanco.",
            precio = 18.00,
            categoria = "Platos de Fondo",
            imagen = R.drawable.ic_launcher_foreground
        )
    )
}