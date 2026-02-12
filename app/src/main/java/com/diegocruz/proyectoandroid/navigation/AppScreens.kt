package com.diegocruz.proyectoandroid.navigation

sealed class AppScreens (val route: String){

    object Inicio: AppScreens("inicio")
    object Formulario: AppScreens("formulario")
    object Resultados: AppScreens("resultados")
    object MiPerfil: AppScreens("miPerfil")

    object Amigos: AppScreens("amigos")

}