package com.diegocruz.proyectoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.diegocruz.proyectoandroid.screens.Formulario
import com.diegocruz.proyectoandroid.screens.Inicio
import com.diegocruz.proyectoandroid.screens.Resultados

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        //Inicio()
        // Formulario()
         Resultados()
        }
    }
}


