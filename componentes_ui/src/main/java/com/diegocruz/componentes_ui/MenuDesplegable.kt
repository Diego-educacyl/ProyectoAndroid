package com.diegocruz.componentes_ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuDesplegable(
    opciones: List<String>,
    modifier: Modifier = Modifier,
    iconoMenu: ImageVector = Icons.Default.MoreVert,
    onOpcionSeleccionada: (String) -> Unit
) {
    var expandido by remember { mutableStateOf(false) }

    IconButton(onClick = { expandido = true }) {
        Icon(
            imageVector = iconoMenu,
            contentDescription = "Menú"
        )
    }

    DropdownMenu(
        expanded = expandido,
        onDismissRequest = { expandido = false }
    ) {
        opciones.forEach { opcion ->
            DropdownMenuItem(
                text = { Text(opcion) },
                onClick = {
                    expandido = false
                    onOpcionSeleccionada(opcion)
                }
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewMenuDesplegable() {

    val listaOpciones = listOf("opcion1", "opcion2", "opcion3")
    var opcionSeleccionada by remember { mutableStateOf("") }

Column(modifier = Modifier.padding(16.dp)) {
    MenuDesplegable(
        opciones = listaOpciones,
        iconoMenu = Icons.Default.Menu
    ) { opcion ->
        when (opcion) {
            "opcion1" -> opcionSeleccionada = "opcion1"
            "opcion2" -> opcionSeleccionada = "opcion2"
            "opcion3" -> opcionSeleccionada = "opcion3"
        }

    }
    Spacer(modifier = Modifier.height(16.dp))
    Text("Escogio la opcion: ${opcionSeleccionada}")
}
}