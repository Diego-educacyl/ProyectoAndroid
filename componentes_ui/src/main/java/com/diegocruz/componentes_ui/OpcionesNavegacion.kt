package com.diegocruz.componentes_ui

import androidx.compose.ui.graphics.vector.ImageVector

//data class que contiene las opciones de navegacion
// para la barra inferior de navegacion y el panel lateral de navegacion
data class OpcionesNavegacion(
    val etiqueta: String,
    val icono: ImageVector,
    val ruta: String
)