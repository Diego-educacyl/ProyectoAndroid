package com.diegocruz.proyectoandroid.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.SesionData
import com.diegocruz.proyectoandroid.localdb.UsuariosData
import com.diegocruz.proyectoandroid.navigation.AppScreens
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Inicio(navController: NavHostController) {

    //***se crea un instancia a la DB, para consultar los usuarios registrados en la nube y poder acceder ala coleccion
    val dbFirebase = Firebase.firestore

    var email by remember { mutableStateOf("") }
    var contrasena = rememberTextFieldState()
    var passVisible by remember { mutableStateOf(false) }

    var context = LocalContext.current
    //***se cambia a dbl para la base de datos local, para hace operacion es con los metodos Dao
    //se agrega soluciion temporal de corrutinas y se contruye
    val dbl = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    //***obtencion del Dao para realizar el crud sobre la base de datos local
    var usuarioid: UsuariosData?


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inicio de sesion", fontSize = 20.sp) },
                modifier = Modifier.height(80.dp),
                colors = topAppBarColors(
                    containerColor = Color(0xFF3F51B5),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Bienvenid@",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { if (it.length < 30) email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(15.dp))

            OutlinedSecureTextField(
                state = contrasena,
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passVisible = !passVisible }) {
                        Icon(
                            imageVector = if (passVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = if (passVisible) "Ocultar contraseña" else "Mostrar contraseña"
                        )
                    }
                },
                textObfuscationMode = if (passVisible) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped
            )
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    //****comprueba se algun campo esta vacio
                    if (email.isBlank() || contrasena.text.isBlank()) {
                        Toast.makeText(
                            context,
                            "Los campos no pueden estar vacios",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        //***sino esta vacio, se inicia seccion
                        //se realiza una consulta en la based e datos en la nube parra recuperar
                        // el documento (usuario) cuyo email coicide con el teclado
                        dbFirebase.collection("Usuarios").document(email).get()
                            .addOnSuccessListener { usuario ->
                                //se crea un mapa mutable ocn los datos de usuario si existe
                                //esto suceden el firebase en la variable usr se van a almacenar los datos del usuario
                                val usr = usuario.data
                                // se verifica si el usuario no es null, es decir si existe en la nube
                                if (usr != null) {
                                    //se obtene el email y la contraseñadel usuario
                                    val emailUsr = usr["email"] as String
                                    val pwd = usr["password"] as String
                                    //se revisan que existan los campos
                                    if (emailUsr.isNotEmpty() && pwd.isNotEmpty()) {
                                        //obtener el usuarioid de la base de datos local, se recuperamos lo datos del usuario en la dbl atravez del email
                                        usuarioid = dbl.usuarioDao().getUnUser(emailUsr)
                                        //se verifica que la contraseña del firebase y la DBL sean iguales y que el usuarioid no sea null
                                        if (pwd == contrasena.text && usuarioid != null) {

                                            val formatFecha =
                                                SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                            val fecha = formatFecha.format(Date())
                                            //creamos el objeto de session par ainsertar la base de datps
                                            //se llama primero a la dataclass y se pasan los parametros o las columnas
                                            val sesionData = SesionData(
                                                idUsuario = usuarioid!!.idUsuario,
                                                fechaInicio = fecha
                                            )
                                            //se inserta la sesion utilizando el procediemtio dao, solo se llama la bdl,
                                            //que tiene almacenado el resto del codigo se llama a la sesionDao
                                            // y a la funcion nuevasesion se le pasa como parametro la variable sesiondata
                                            // que tiene los datos de las columnas
                                            dbl.sesionDao().nuevaSesion(sesionData)

                                            //se actualiza la navegacion del boton, en caso de iniciar la sesion
                                            //como route se pone que se dirija a formulario por el momento
                                            //llamammos el manejador de pantalla AppScreens ,
                                            // luiego la pantala a la que nos vamos a dirigir y finament la palabra route
                                            navController.navigate(route = AppScreens.MiPerfil.route)
                                            Toast.makeText(
                                                context,
                                                "Sesion iniciada",
                                                Toast.LENGTH_SHORT
                                            ).show()

                                        } else {
                                            Toast.makeText(
                                                context,
                                                "Credenciales invalidas",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }

                                    } else {
                                        Toast.makeText(
                                            context,
                                            "Datos del usuario incompletos",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                } else {
                                    Toast.makeText(context, "Usuario no existe", Toast.LENGTH_SHORT)
                                        .show()
                                }
                            }.addOnFailureListener {
                                Toast.makeText(
                                    context,
                                    "Error al iniciar sesion",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2196F3),
                    contentColor = Color.White
                )
            ) {
                Text(text = "Iniciar sesion")
            }
            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = {
                navController.navigate(route = AppScreens.Formulario.route)
            },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2196F3),
                    contentColor = Color.White
                )
            ){
                Text(text = "Registrarse")
            }

        }
    }
}
