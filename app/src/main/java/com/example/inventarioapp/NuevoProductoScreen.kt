package com.example.inventarioapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun NuevoProductoScreen(
    onGuardar: (Producto) -> Unit
) {

    var txtNombre by remember { mutableStateOf("") }
    var txtCat by remember { mutableStateOf("") }
    var txtPrecio by remember { mutableStateOf("") }
    var txtStock by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp) // Un padding un poco más generoso
    ) {
        Text(
            text = "Registro de Productos",
            style = MaterialTheme.typography.titleLarge // Cambiamos el estilo
        )

        Spacer(Modifier.height(20.dp))

        // Agregamos fillMaxWidth para que el botón y campos se vean bien
        OutlinedTextField(
            value = txtNombre,
            onValueChange = { txtNombre = it },
            label = { Text("Nombre del artículo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = txtCat,
            onValueChange = { txtCat = it },
            label = { Text("Categoría") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = txtPrecio,
            onValueChange = { txtPrecio = it },
            label = { Text("Precio unitario") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = txtStock,
            onValueChange = { txtStock = it },
            label = { Text("Cantidad en stock") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(Modifier.height(30.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {

                if (txtNombre.isBlank()) return@Button


                val p = txtPrecio.toDoubleOrNull() ?: 0.0
                val s = txtStock.toIntOrNull() ?: 0

                val item = Producto(txtNombre, txtCat, p, s)
                onGuardar(item)
            }
        ) {
            Text("Añadir al Inventario")
        }
    }
}