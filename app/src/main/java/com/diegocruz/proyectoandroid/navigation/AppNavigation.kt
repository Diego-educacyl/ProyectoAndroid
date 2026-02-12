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
    //PARA QUE GUARDE LA SESION INICIADA Y NO TENGA QUE HACE LOGIN CADA VEZ QUE SE INICIA LA APLICACION *
    // *se obtiene el contexto
    val context = LocalContext.current
    //se crea una instancia de la bdl
    val dbl = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()
    //se crea una constante  estadoSesion que obtiene el estado de la sesion de la base de datos
    val estadoSesion = dbl.sesionDao().getEstadoSesion()



    val navController = rememberNavController()
    // se cambia el startDestination segun si hay una sesion iniciada o no

    NavHost(navController = navController, startDestination = if (estadoSesion != null) AppScreens.Formulario.route else AppScreens.Inicio.route) {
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
