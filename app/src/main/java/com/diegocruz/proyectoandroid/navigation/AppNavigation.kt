package com.diegocruz.proyectoandroid.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diegocruz.proyectoandroid.screens.Formulario
import com.diegocruz.proyectoandroid.screens.Inicio
import com.diegocruz.proyectoandroid.screens.Resultados

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.Formulario.route) {
        composable(route = AppScreens.Inicio.route) {
            Inicio(navController)
        }
        composable(route = AppScreens.Formulario.route) {
            BackHandler(enabled = true) {}
            Formulario(navController)
        }
        composable(route = AppScreens.Resultados.route) {
            BackHandler(enabled = true) {}
            Resultados(navController)
        }
    }
}
