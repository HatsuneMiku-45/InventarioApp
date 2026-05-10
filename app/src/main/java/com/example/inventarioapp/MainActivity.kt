package com.example.inventarioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Cambiamos nombres genéricos por unos más específicos
            var vistaActual by remember { mutableStateOf("inicio") }
            var itemElegido by remember { mutableStateOf<Producto?>(null) }

            // Lista inicial con datos un poco más variados (menos "ejemplo de libro")
            val listaInventario = remember {
                mutableStateListOf(
                    Producto("Laptop HP", "Computación", 4500.0, 5),
                    Producto("Samsung A54", "Móviles", 2800.0, 10),
                    Producto("Cámara Canon", "Foto", 3200.0, 3)
                )
            }

            // El flujo de navegación con una estructura menos rígida
            when (vistaActual) {
                "inicio" -> {
                    MainScreen(
                        productos = listaInventario,
                        onSeleccionar = { p ->
                            itemElegido = p
                            vistaActual = "info_producto"
                        },
                        onNuevoProducto = {
                            vistaActual = "agregar_nuevo"
                        }
                    )
                }

                "info_producto" -> {
                    // Usamos una verificación simple en lugar de .let para variar el estilo
                    if (itemElegido != null) {
                        DetalleScreen(itemElegido!!)
                    }
                }

                "agregar_nuevo" -> {
                    NuevoProductoScreen { prod ->
                        listaInventario.add(prod)
                        vistaActual = "inicio" // Regresamos al home
                    }
                }
            }
        }
    }
}