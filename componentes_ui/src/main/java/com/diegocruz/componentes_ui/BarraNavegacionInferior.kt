package com.diego.uicomponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.tooling.preview.Preview

import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.diegocruz.componentes_ui.OpcionesNavegacion


@Composable
fun BarraNavegacionInferior(
    navController: NavController,
    botones: List<OpcionesNavegacion>,
    rutaActual: String?
) {
    NavigationBar {
        botones.forEach { item ->
            val seleccionado = rutaActual == item.ruta

            NavigationBarItem(
                selected = seleccionado,
                onClick = {
                    if (!seleccionado) {
                        navController.navigate(item.ruta)
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icono,
                        contentDescription = item.etiqueta
                    )
                },
                label = {
                    Text(text = item.etiqueta)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBarraNavegacionInferior() {
    // NavController simulado para el preview
    val navController = rememberNavController()

    // Lista de botones de ejemplo
    val items = listOf(
        OpcionesNavegacion(
            etiqueta = "Inicio",
            icono = Icons.Default.Home,
            ruta = "inicio"
        ),
        OpcionesNavegacion(
            etiqueta = "Perfil",
            icono = Icons.Default.Person,
            ruta = "perfil"
        ),
        OpcionesNavegacion(
            etiqueta = "Ajustes",
            icono = Icons.Default.Settings,
            ruta = "ajustes"
        )
    )

    val rutaActual = "inicio"

    MaterialTheme {
        BarraNavegacionInferior(
            navController = navController,
            botones = items,
            rutaActual = rutaActual
        )
    }
}