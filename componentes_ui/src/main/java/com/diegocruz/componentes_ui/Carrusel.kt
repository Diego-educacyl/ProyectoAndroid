package com.diegocruz.componentes_ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun <E> Carrusel(
    elementos: List<E>,
    espaciadoElementos: Int = 12,
    margenContenido: Int = 16,
    contenido: @Composable (E) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(espaciadoElementos.dp),
        contentPadding = PaddingValues(horizontal = margenContenido.dp)
    ) {
        items(elementos) { elemento ->
            contenido(elemento)
        }
    }
}
