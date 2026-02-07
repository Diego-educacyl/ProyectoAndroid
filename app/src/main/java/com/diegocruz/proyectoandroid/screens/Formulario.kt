package com.diegocruz.proyectoandroid.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.UsuarioDao
import com.diegocruz.proyectoandroid.localdb.UsuariosData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Formulario(){

    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var incorporacion by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    //patron para el correo electronico
    val emailRegex = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]\\.[a-zA-Z]{2,}")

    //se obtiene el contexto actual necesario para construir la base de datos actual y mostrar los toast
    val context = LocalContext.current

    //se crea una instancia de la base de datos local, indicando el contexto, la clase abstracta base de datos
    // y el nombre del archivo permitiendo consultas en el hilo principal
    val db = Room.databaseBuilder( context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    //obtencion del DAO, es decir, la interfaz para realizar operaciones CRUD sobre la tabla y la estructura
    //usuarioD es un objeto creado a partir de la interfaz UsuarioDao que recibira el dao de la base de datos
    //la base de datos esta en AppDB en una clase abstracta, esta clase contien un metodo abstracto llamado usuarioDaoque devuelve
    //el metodo interactua con la interfaz UsuarioDao para realizar operaciones CRUD sobre la tabla de usuarios
    //estas operaciones se almacenan en usuarioD que es un objeto que se crea a partir de la interfaz UsuarioDao
    val usuarioD: UsuarioDao = db.usuarioDao()
    //usuarioem almacenara el email para luego constatar que es unico
    var usuarioem: UsuariosData?

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.height(50.dp),

                title = { Text("Registrar un usuario", fontSize = 20.sp) },
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )

            )

        }

    ){innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)

        ){}

}










}
