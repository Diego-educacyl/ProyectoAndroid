package com.diegocruz.proyectoandroid.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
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
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.UsuarioDao
import com.diegocruz.proyectoandroid.localdb.UsuariosData
import com.diegocruz.proyectoandroid.navigation.AppScreens
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Formulario(navController: NavHostController) {

    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var showDatepicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    var incorporacion by remember { mutableStateOf("") }
    val contrasena = rememberTextFieldState()
    var passVisible by remember { mutableStateOf(false) }
    val listaGeneros = listOf("Hombre", "Mujer", "Otro")
    val (genero, setGenero) = remember { mutableStateOf(listaGeneros[0]) }

    val emailRegex = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
    val context = LocalContext.current

    val db = Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
        .allowMainThreadQueries().build()

    val usuarioD: UsuarioDao = db.usuarioDao()
    var usuarioem: UsuariosData?
    val dbfire = FirebaseFirestore.getInstance()

    lateinit var auth: FirebaseAuth
    auth = Firebase.auth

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
                onValueChange = { if (it.length < 40) nombre = it },
                label = { Text("Nombre del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = apellidos,
                onValueChange = { if (it.length < 50) apellidos = it },
                label = { Text("Apellidos del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { if (it.length < 50) email = it },
                label = { Text("Email del usuario") },
                modifier = Modifier.width(300.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedSecureTextField(
                state = contrasena,
                label = { Text("Contraseña") },
                modifier = Modifier.width(300.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passVisible = !passVisible }) {
                        Icon(
                            imageVector = if (passVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = null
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
                modifier = Modifier.width(300.dp),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { showDatepicker = !showDatepicker }) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = null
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
                                val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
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
                    DatePicker(state = datePickerState, showModeToggle = false)
                }
            }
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
                        RadioButton(selected = (text == genero), onClick = null)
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
                    usuarioem = usuarioD.getUnUser(email)
                    when {
                        nombre.isBlank() -> Toast.makeText(
                            context,
                            "El nombre no puede estar vacio",
                            Toast.LENGTH_SHORT
                        ).show()

                        apellidos.isBlank() -> Toast.makeText(
                            context,
                            "Los apellidos no pueden estar vacios",
                            Toast.LENGTH_SHORT
                        ).show()

                        email.isBlank() -> Toast.makeText(
                            context,
                            "El email no puede estar vacio",
                            Toast.LENGTH_SHORT
                        ).show()

                        !email.matches(emailRegex) -> Toast.makeText(
                            context,
                            "El email no es valido",
                            Toast.LENGTH_SHORT
                        ).show()

                        contrasena.text.length < 8 -> Toast.makeText(
                            context,
                            "La contraseña debe tener al menos 8 caracteres",
                            Toast.LENGTH_SHORT
                        ).show()

                        incorporacion.isBlank() -> Toast.makeText(
                            context,
                            "La fecha de incorporacion no puede estar vacia",
                            Toast.LENGTH_SHORT
                        ).show()

                        genero.isBlank() -> Toast.makeText(
                            context,
                            "El genero no puede estar vacio",
                            Toast.LENGTH_SHORT
                        ).show()

                        usuarioem != null -> Toast.makeText(
                            context,
                            "El email ya esta registrado",
                            Toast.LENGTH_SHORT
                        ).show()

                        else -> {
                            auth.createUserWithEmailAndPassword(email, contrasena.text.toString())
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        //val uid = auth.currentUser?.uid ?: return@addOnCompleteListener

                                        val usr = UsuariosData(
                                            nombreUsuario = nombre,
                                            apellidosUsuario = apellidos,
                                            incorporacionUsuario = incorporacion,
                                            email = email,
                                            genero = genero
                                        )
                                        usuarioD.nuevoUsuario(usr)

                                        val data = mapOf(
                                            "nombre" to nombre,
                                            "apellidos" to apellidos,
                                            "incorporacion" to incorporacion,
                                            "email" to email,
                                            "password" to contrasena.text.toString()
                                        )
                                        dbfire.collection("usuarios").document(email)
                                            .set(data)
                                            .addOnSuccessListener { println("datos guardados correctamente") }
                                            .addOnFailureListener { println("error al guardar los datos ") }

                                        Toast.makeText(
                                            context,
                                            "Usuario registrado correctamente",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        navController.navigate(route = AppScreens.Inicio.route)
                                    }
                                }
                                .addOnFailureListener { e ->
                                    Toast.makeText(
                                        context,
                                        "Error de Firestore: ${e.message}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }


                        //else {

//                            Log.e("Registro", "Firebase error: ${task.exception?.message}")
//                            Toast.makeText(
//                                context,
//                                "Error Firebase: ${task.exception?.message}",
//                                Toast.LENGTH_LONG
//                            ).show()

                        //}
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
