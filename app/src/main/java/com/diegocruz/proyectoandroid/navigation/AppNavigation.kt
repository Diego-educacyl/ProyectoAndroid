package com.diegocruz.proyectoandroid.navigation

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diegocruz.proyectoandroid.screens.Amigos
import com.diegocruz.proyectoandroid.screens.Formulario
import com.diegocruz.proyectoandroid.screens.Inicio
import com.diegocruz.proyectoandroid.screens.Resultados
import com.diegocruz.proyectoandroid.screens.MiPerfil
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

@Composable
fun AppNavigation() {

    val context = LocalContext.current
    val navController = rememberNavController()
    lateinit var auth: FirebaseAuth
    auth = Firebase.auth

    NavHost(navController = navController, startDestination = if (auth != null) AppScreens.MiPerfil.route else AppScreens.Inicio.route) {
        composable(route = AppScreens.Inicio.route) {
            Inicio(navController)
        }
        composable(route = AppScreens.Formulario.route) {
            BackHandler(enabled = true) {
                Toast.makeText(context, "Presionaste atras pero esta restringido volver", Toast.LENGTH_SHORT).show()
            }
            Formulario(navController)
        }
        composable(route = AppScreens.Resultados.route) {
            BackHandler(enabled = true) {
                Toast.makeText(context, "Presionaste atras pero esta restringido volver", Toast.LENGTH_SHORT).show()
            }
            Resultados(navController)
        }
        composable(route = AppScreens.MiPerfil.route) {
            MiPerfil(navController)
        }
        composable(route = AppScreens.Amigos.route) {
            Amigos(navController)
        }
    }
}
