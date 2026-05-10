package com.example.inventarioapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    productos: List<Producto>,
    onSeleccionar: (Producto) -> Unit,
    onNuevoProducto: () -> Unit
) {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = "Inventario",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                onNuevoProducto()
            }
        ) {
            Text("Nuevo Producto")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(productos) { producto ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .clickable {

                            onSeleccionar(producto)
                        }
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(text = producto.nombre)

                        Text(text = producto.categoria)

                        Text(text = "Q${producto.precio}")

                        Text(text = "Stock: ${producto.stock}")
                    }
                }
            }
        }
    }
}