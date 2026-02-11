package com.diegocruz.proyectoandroid.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.room.Room
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.UsuariosData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Resultados(navController: NavHostController) {

    val context = LocalContext.current

    val db = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    var listaUsuarios = mutableListOf<UsuariosData>()
    listaUsuarios = db.usuarioDao().getListaUsuarios().toMutableList()

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.height(80.dp),
                title = { Text("Resultados", fontSize = 20.sp) },
                colors = topAppBarColors(
                    containerColor = Color(0xFF3F51B5),
                    titleContentColor = Color.White
                ),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            Toast.makeText(context, "Volver al formulario", Toast.LENGTH_SHORT)
                                .show()
                        }
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "icono de retorno")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            ) {
                Text(text = "ID", modifier = Modifier.weight(0.5f), textAlign = TextAlign.Center)
                Text(
                    text = "Nombre",
                    modifier = Modifier.weight(1.5f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Apellidos",
                    modifier = Modifier.weight(1.5f),
                    textAlign = TextAlign.Center
                )
                Text(text = "Email", modifier = Modifier.weight(2.5f), textAlign = TextAlign.Center)
                Text(text = "Fecha", modifier = Modifier.weight(2f), textAlign = TextAlign.Center)
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
            ) {

                //muestra los items indexados de la lista de usuarios
                itemsIndexed(listaUsuarios) { index, usuario ->
                    //el indice y luego el usuario en cada fila
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 5.dp)) {
                        //muestra el valor del idUsuario, almacenado en el primer usuario de la lista
                        //asi mismo realizara con todos los atributos del usuario
                        Text(
                            text = usuario.idUsuario.toString(),
                            modifier = Modifier.weight(0.5f),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = usuario.nombreUsuario,
                            modifier = Modifier.weight(1.5f),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "${usuario.apellidosUsuario}",
                            modifier = Modifier.weight(1.5f),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "${usuario.email}",
                            modifier = Modifier.weight(2.5f),
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "${usuario.incorporacionUsuario}",
                            modifier = Modifier.weight(2f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}