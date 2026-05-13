package com.example.restauranteandino.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController, nombreUsuario: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Hola, $nombreUsuario",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "¿Qué deseas hacer hoy?",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        HomeCard(
            titulo = "Ver Menú",
            descripcion = "Explora nuestros platos andinos.",
            onClick = {
                navController.navigate("menu")
            }
        )

        HomeCard(
            titulo = "Mi Pedido",
            descripcion = "Revisa los platos agregados.",
            onClick = {
                navController.navigate("pedidoPerfil")
            }
        )

        HomeCard(
            titulo = "Mi Perfil",
            descripcion = "Consulta tus datos de cliente.",
            onClick = {
                navController.navigate("pedidoPerfil")
            }
        )
    }
}

@Composable
fun HomeCard(
    titulo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}