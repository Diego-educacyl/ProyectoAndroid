package com.diegocruz.proyectoandroid.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.diegocruz.proyectoandroid.localdb.AppDB
import com.diegocruz.proyectoandroid.localdb.Estructura
import com.diegocruz.proyectoandroid.localdb.SesionDao
import com.diegocruz.proyectoandroid.localdb.UsuariosData
import com.diegocruz.proyectoandroid.navigation.AppScreens
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiPerfil(navController: NavHostController) {

    val context = LocalContext.current

    val db = remember {
        Room.databaseBuilder(context, AppDB::class.java, Estructura.DB.NAME)
            .allowMainThreadQueries()
            .fallbackToDestructiveMigration()
            .build()
    }

    val estadoSesion = db.sesionDao().getEstadoSesion()

    val usuarioId = estadoSesion?.idUsuario
    val usuarioActual = if (usuarioId != null) {
        db.usuarioDao().getUser(usuarioId)
    } else {
        null
    }


    var editarPerfil by remember { mutableStateOf(false) }
    var nombre by remember { mutableStateOf(usuarioActual?.nombreUsuario ?: "") }
    var apellidos by remember { mutableStateOf(usuarioActual?.apellidosUsuario ?: "") }
    var email by remember { mutableStateOf(usuarioActual?.email ?: "") }
    //variables para mostrar el calendario
    var showDatepicker by remember { mutableStateOf(false) }
    //imagen calendario
    val datePickerState = rememberDatePickerState()
    var incorporacion by remember { mutableStateOf(usuarioActual?.incorporacionUsuario ?: "") }
    //Maneja textFieldState, manejo avanzado de texto, formularios complejos, devuleve un objeto
    var contrasena = rememberTextFieldState()
    var passVisible by remember { mutableStateOf(false) }
    //lista de generos para el radiobutton
    val listaGeneros = listOf("Hombre", "Mujer", "Otro")
    //variable mutable con el estado del radiobutton
    val (genero, setGenero) = remember { mutableStateOf(listaGeneros[0]) }
    val emailRegex = Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
    var botonAmistades by remember { mutableStateOf(false) }



    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.height(80.dp),
                colors = topAppBarColors(
                    containerColor = Color(0xFF3F51B5),
                    titleContentColor = Color.White
                ),
                title = { Text("Mi Perfil", fontSize = 20.sp) },
                actions = {
                    IconButton(onClick = { navController.navigate(route = AppScreens.Inicio.route) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "LogOut"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(
                modifier = Modifier
                    .padding(15.dp, end = 15.dp, bottom = 5.dp, top = 15.dp, )
                    .clickable {

                        botonAmistades = !botonAmistades
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFCDDC39)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = usuarioActual!!.nombreUsuario.take(1).uppercase(),
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .padding(start = 20.dp)
                ) {
                    Text(
                        "${usuarioActual!!.nombreUsuario} ${usuarioActual.apellidosUsuario}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        usuarioActual.email,
                        fontSize = 15.sp
                    )

                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    modifier = Modifier
                        .padding(10.dp)
                        .size(20.dp),
                    onClick = { editarPerfil = !editarPerfil },
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar"
                    )
                }
            }
            Row(
                modifier = Modifier.padding(start = 15.dp, end = 15.dp)
            ) {
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray
                    )
                ) {
                    Text(text = "Mis amistades")
                }
            }

            if (editarPerfil) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Transparent)
                        .clickable { editarPerfil = false },
                ) {

                    Box(
                        modifier = Modifier
                            .padding(20.dp)
                            .padding(top = 80.dp)
                            .clickable {}
                            .wrapContentSize()
                            .background(Color.White.copy(alpha = 0.9f))
                    ) {
                        IconButton(
                            onClick = { editarPerfil = false },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Cerrar"
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally

                        ) {

                            Text(
                                "Hola, ${usuarioActual!!.nombreUsuario}",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )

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
                                                    SimpleDateFormat(
                                                        "dd/MM/yyyy",
                                                        Locale.getDefault()
                                                    )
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


                            Button(onClick = {
                                if (!email.isBlank() && !email.matches(emailRegex)) {
                                    Toast.makeText(
                                        context,
                                        "El email no cumple con los requisitos",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    val usr = UsuariosData(
                                        idUsuario = usuarioActual!!.idUsuario,
                                        nombreUsuario = if (nombre.isBlank()) {
                                            usuarioActual.nombreUsuario
                                        } else {
                                            nombre
                                        },
                                        apellidosUsuario = if (apellidos.isBlank()) {
                                            usuarioActual.apellidosUsuario
                                        } else {
                                            apellidos
                                        },
                                        incorporacionUsuario = if (incorporacion.isBlank()) {
                                            usuarioActual.incorporacionUsuario
                                        } else {
                                            incorporacion
                                        },
                                        email = if (email.isBlank()) {
                                            usuarioActual.email
                                        } else {
                                            email
                                        },
                                        genero = genero
                                    )

                                    db.usuarioDao().actualizarUsuario(usr)

                                    Toast.makeText(
                                        context,
                                        "Perfil actualizado correctament",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                }
                            }
                            ) {
                                Text("Actualizar perfil")
                            }
                        }
                    }
                }
            }//if

        }
    }
}

@Preview(showBackground = true)
@Composable
fun MiPerfilPreview() {
    MiPerfil(navController = rememberNavController())
}