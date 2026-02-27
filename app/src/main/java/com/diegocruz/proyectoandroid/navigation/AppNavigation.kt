package com.diegocruz.proyectoandroid.navigation

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.screens.Amigos
import com.diegocruz.proyectoandroid.screens.Formulario
import com.diegocruz.proyectoandroid.screens.Inicio
import com.diegocruz.proyectoandroid.screens.Resultados
import com.diegocruz.proyectoandroid.screens.MiPerfil
@Composable
fun AppNavigation() {

    val context = LocalContext.current

    val dbl = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    val estadoSesion = dbl.sesionDao().getEstadoSesion()

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = if (estadoSesion != null) AppScreens.MiPerfil.route else AppScreens.Inicio.route) {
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
