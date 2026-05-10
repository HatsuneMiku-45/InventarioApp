package com.example.inventarioapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetalleScreen(producto: Producto) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Detalle del Producto",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Nombre: ${producto.nombre}")

        Spacer(modifier = Modifier.height(10.dp))

        Text("Categoría: ${producto.categoria}")

        Spacer(modifier = Modifier.height(10.dp))

        Text("Precio: Q${producto.precio}")

        Spacer(modifier = Modifier.height(10.dp))

        Text("Stock: ${producto.stock}")
    }
}