package com.diegocruz.proyectoandroid.screens

import android.content.ContentValues.TAG
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.*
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Inicio(navController: NavHostController) {
    val dbFirebase = Firebase.firestore
    var email by remember { mutableStateOf("") }
    val contrasena = rememberTextFieldState()
    var passVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val dbl = remember {
        Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
            .allowMainThreadQueries() .build()
    }

    lateinit var auth: FirebaseAuth
    auth = Firebase.auth


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inicio de sesión", fontSize = 20.sp) },
                modifier = Modifier.height(80.dp),
                colors = topAppBarColors(
                    containerColor = Color(0xFF3F51B5),
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Bienvenid@", fontSize = 32.sp, fontWeight = FontWeight.Bold)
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
                        Icon(imageVector = if (passVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff, contentDescription = null)
                    }
                },
                textObfuscationMode = if (passVisible) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped
            )
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (contrasena.text.isBlank() || email.isBlank()) {
                        Toast.makeText(
                            context,
                            "No puede haber campos en blanco",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        auth.signInWithEmailAndPassword(
                            email,
                            contrasena.text.toString()
                        ).addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                Log.d(TAG, "Login OK: ${auth.currentUser?.email}")

                                Toast.makeText(
                                    context,
                                    "Usuario inició sesión",
                                    Toast.LENGTH_SHORT
                                ).show()

                                navController.navigate(AppScreens.MiPerfil.route)
                            } else {
                                val ex = task.exception
                                when (ex) {
                                    is FirebaseAuthInvalidCredentialsException -> {
                                        Log.e(TAG, "Credenciales inválidas para: $email")
                                        Toast.makeText(
                                            context,
                                            "Email o contraseña incorrectos",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                    else -> {
                                        Log.e(TAG, "Error inesperado", ex)
                                        Toast.makeText(
                                            context,
                                            ex?.message ?: "Error desconocido",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }
                        }
                    }
                }
            ) {
                Text(text = "Iniciar sesión")
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { navController.navigate(AppScreens.Formulario.route) }, modifier = Modifier.fillMaxWidth()) {
                Text("Registrarse")
            }
        }
    }
}

