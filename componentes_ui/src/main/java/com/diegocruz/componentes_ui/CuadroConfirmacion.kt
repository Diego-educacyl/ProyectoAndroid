package com.diegocruz.componentes_ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CuadroConfirmacion(
    mostrar: Boolean,
    titulo: String,
    mensaje: String,
    colorTitulo: Color = MaterialTheme.colorScheme.primary,
    colorMensaje: Color = MaterialTheme.colorScheme.onSurface,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    if (mostrar) {
        AlertDialog(
            onDismissRequest = onCancelar,
            title = {
                Text(
                    text = titulo,
                    color = colorTitulo,
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = mensaje,
                    color = colorMensaje,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = onConfirmar) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = onCancelar) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCuadroConfirmacion() {

    var mostrarTexto by remember { mutableStateOf(false) }

    Button(onClick = { mostrarTexto = true }) {
        Text("Mostrar diálogo")
    }

    CuadroConfirmacion(
        mostrar = mostrarTexto,
        titulo = "eliminar amigo",
        mensaje = "estas apunto de elimnar tu amigo de la lista de amigos",
        onConfirmar = { mostrarTexto = false },
        onCancelar = { mostrarTexto = false }
    )
}