package com.diegocruz.proyectoandroid.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.UsuarioDao
import com.diegocruz.proyectoandroid.localdb.UsuariosData
import com.diegocruz.proyectoandroid.navigation.AppScreens
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Formulario(navController: NavHostController) {

    //remember estado generico del compose, guarda un string y funciona con TextField
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    //variables para mostrar el calendario
    var showDatepicker by remember { mutableStateOf(false) }
    //imagen calendario
    val datePickerState = rememberDatePickerState()
    var incorporacion by remember { mutableStateOf("") }
    //Maneja textFieldState, manejo avanzado de texto, formularios complejos, devuleve un objeto
    var contrasena = rememberTextFieldState()
    var passVisible by remember { mutableStateOf(false) }
    //lista de generos para el radiobutton
    val listaGeneros = listOf("Hombre", "Mujer", "Otro")
    //variable mutable con el estado del radiobutton
    val (genero, setGenero) = remember { mutableStateOf(listaGeneros[0]) }


    //patron para el correo electronico

    val emailRegex = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")

    //se obtiene el contexto actual necesario para construir la base de datos actual y mostrar los toast
    val context = LocalContext.current

    //se crea una instancia de la base de datos local, indicando el contexto, la clase abstracta base de datos
    // y el nombre del archivo permitiendo consultas en el hilo principal
    val db = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    //obtencion del DAO, es decir, la interfaz para realizar operaciones CRUD sobre la tabla y la estructura
    //usuarioD es un objeto creado a partir de la interfaz UsuarioDao que recibira el dao de la base de datos
    //la base de datos esta en AppDB en una clase abstracta, esta clase contien un metodo abstracto llamado usuarioDaoque devuelve
    //el metodo interactua con la interfaz UsuarioDao para realizar operaciones CRUD sobre la tabla de usuarios
    //estas operaciones se almacenan en usuarioD que es un objeto que se crea a partir de la interfaz UsuarioDao
    val usuarioD: UsuarioDao = db.usuarioDao()
    //usuarioem almacenara el email para luego constatar que es unico
    var usuarioem: UsuariosData?

    //******una vez hecha la conexion con firebase
    //se crea un instacia de acceso a la base de datos Firestore.devuelve  una instancia del cliente de Firestore asocidada con la aplicacion.
    //al guardas en dbfire, se puede utilizar operaciones coomo acceder a colecciones, cocumentos, insert o consultar datos.

    val dbfire = FirebaseFirestore.getInstance()



    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.height(80.dp),
                title = { Text("Registrar un usuario", fontSize = 20.sp) },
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
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    if (it.length < 40) {
                        nombre = it
                    }
                },
                label = { Text("Nombre del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = apellidos,
                onValueChange = {
                    if (it.length < 50) {
                        apellidos = it
                    }
                },
                label = { Text("Apellidos del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    if (it.length < 50) {
                        email = it
                    }
                },
                label = { Text("Email del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedSecureTextField(
                state = contrasena,
                label = { Text("Contraseña") },
                modifier = Modifier.width(300.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                //trailingICon indica que se muestra un icono interactivo
                trailingIcon = {
                    IconButton(onClick = { passVisible = !passVisible }) {
                        Icon(
                            imageVector = if (passVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passVisible) "Ocultar contraseña" else "Mostrar contraseña"
                        )
                    }
                },
                textObfuscationMode = if (passVisible) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = incorporacion,
                onValueChange = {},
                label = { Text("Fecha de incorporacion") },
                modifier = Modifier
                    .width(300.dp),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatepicker = !showDatepicker }) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "Fecha de incorporacion"
                        )
                    }
                }
            )
            if (showDatepicker) {
                DatePickerDialog(
                    onDismissRequest = { showDatepicker = false },
                    confirmButton = {
                        Button(onClick = {
                            datePickerState.selectedDateMillis?.let { millis ->
                                val formato =
                                    SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                incorporacion = formato.format(Date(millis))
                            }
                            showDatepicker = false
                        }) {
                            Text("Aceptar")
                        }
                    },
                    dismissButton = {
                        Button(onClick = { showDatepicker = false }) {
                            Text("Cancelar")
                        }
                    }
                ) {
                    DatePicker(
                        state = datePickerState,
                        showModeToggle = false
                    )
                }
            }//if
            Spacer(modifier = Modifier.height(20.dp))
            Row(modifier = Modifier.selectableGroup()) {
                listaGeneros.forEach { text ->
                    Row(
                        Modifier
                            .height(56.dp)
                            .selectable(
                                selected = (text == genero),
                                onClick = { setGenero(text) },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        RadioButton(
                            selected = (text == genero),
                            onClick = null // null recommended for accessibility with screen readers
                        )
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                        )
                    }
                }
            }


            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    usuarioem =
                        usuarioD.getUnUser(email) //se obtiene el usuario con el email

                    //validaciones basicas
                    when {
                        nombre.isBlank() -> {
                            Toast.makeText(
                                context,
                                "El nombre no puede estar vacio",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        apellidos.isBlank() -> {
                            Toast.makeText(
                                context,
                                "Los apellidos no pueden estar vacios",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        email.isBlank() -> {
                            Toast.makeText(
                                context,
                                "El email no puede estar vacio",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        //email concuerdad con la reglas de emailRegex
                        !email.matches(emailRegex) -> {
                            Toast.makeText(
                                context,
                                "El email no es valido",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        contrasena.text.length < 8 -> {
                            Toast.makeText(
                                context,
                                "La contraseña debe tener al menos 8 caracteres",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        incorporacion.isBlank() -> {
                            Toast.makeText(
                                context,
                                "La fecha de incorporacion no puede estar vacia",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        genero.isBlank() -> {
                            Toast.makeText(
                                context,
                                "El genero no puede estar vacio",
                                Toast.LENGTH_SHORT
                            ).show()
                        }


                        usuarioem != null -> {
                            Toast.makeText(
                                context,
                                "El email ya esta registrado",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        else -> {
                            //Almacena los datos en la base de datos Room
                            //se crea una instancia usr del objeto UsuariosData con los datos ingresados por el usuario
                            val usr = UsuariosData(
                                nombreUsuario = nombre,
                                apellidosUsuario = apellidos,
                                incorporacionUsuario = incorporacion,
                                email = email,
                                genero = genero
                            )
                            //esta llamando a la funcion nuevo usuario del objeto usuarioD, recordemos que usuarioD,
                            // tiene las funciones que estan en la interface usuarioDao o el DAO y le pasa el objeto usr con todos los datos
                            usuarioD.nuevoUsuario(usr)

                            //*****esta parte se anexa>>>Firebase: se crea un mapa de String con los pares clave-valor,
                            // cada par representan un campo y el valor que toma para ese usuario
                            val data = mapOf(
                                "nombre" to nombre,
                                "apellidos" to apellidos,
                                "incorporacion" to incorporacion,
                                "email" to email,
                                "password" to contrasena.text
                            )
                            //**** se accede a la coleccion Usuarios y se selecciona un documento identificado por el email, que sera el docuemnto donde se va a guardar
                            //los datos y que sera el identificador (email). si no exite un docuemnto con ese mismo nombre (email), se crea uno nuevo dentro de ususarios y si ya existe
                            //y se cobre escribe la informacion
                            dbfire.collection("Usuarios").document(email)
                                .set(data) //guarda el mapa de datos(los campos y valores) en el documento usuario. para eliminar .delete()
                                .addOnSuccessListener {//Gestiona el resultado de la  operacion realizada utilizando el addOnSuccessLsitener
                                    //para cuando se ha realizado correctamente o addOnFailureListener para cuando falla
                                    println("datos guardados correctamente");
                                }
                                .addOnFailureListener {
                                    println("error al guardar los datos ");
                                }


                            //db.usuarioDao().nuevoUsuario(usr) //Alternativa pasa directamente a la interface
                            Toast.makeText(
                                context,
                                "Usuario registrado correctamente",
                                Toast.LENGTH_SHORT
                            ).show()

                            navController.navigate(route = AppScreens.Inicio.route)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2196F3),
                    contentColor = Color.White
                )
            ) {
                Text("Registrar Usuario")
            }
        }
    }

}


