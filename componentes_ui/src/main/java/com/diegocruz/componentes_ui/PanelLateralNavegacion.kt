package com.diego.uicomponents

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.diegocruz.componentes_ui.OpcionesNavegacion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanelLateralNavegacion(
    navController: NavController,
    opciones: List<OpcionesNavegacion>,
    contenidoPantalla: @Composable () -> Unit
) {
    var drawerAbierto by remember { mutableStateOf(false) }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                opciones.forEach { opcion ->
                    NavigationDrawerItem(
                        label = { Text(opcion.etiqueta) },
                        selected = false,
                        icon = {
                            Icon(
                                imageVector = opcion.icono,
                                contentDescription = opcion.etiqueta
                            )
                        },
                        onClick = {
                            drawerAbierto = false
                            navController.navigate(opcion.ruta)
                        }
                    )
                }
            }
        },
        gesturesEnabled = drawerAbierto
    ) {
        contenidoPantalla()
    }
}


