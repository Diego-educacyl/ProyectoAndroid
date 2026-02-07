package com.diegocruz.proyectoandroid.localdb

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey


//define una entidad UsuariosData, que sera almacenada en una tabla room
//la clave primaria es idUsuario auto generada y auto incrementada

//Tabla Usuario
//llama la tabla, por medio de archivo.kt.nombre del objeto.variable con el nombre de la tabla
//parametros de Entity, tablename, indices
@Entity(tableName = Estructura.Usuario.TABLE_NAME,
    //crea un indiceSQL, indica la columna de la tabla sobre la que se crea el indice en este caso"EMAIL"
    //indica que el valor debe ser unico
    //el correo electronico debe ser unico, indices guarada la orden.
    indices = [Index(value = [Estructura.Usuario.EMAIL], unique = true)])

//se crea la clase de datos con el nombre el archivo actual
data class UsuariosData(
    //se va a crear la tabla en codigo, clave primaria autogenerada y la informacion de la columna en
    //columnaInfo, se debe poner la valiable que esta en esta columna y sera clave primaria y inicializarla
    //el nombre idUsuario es el dado a la variable IDUSUARIO en la clase Estructura
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Estructura.Usuario.IDUSUARIO)
    val idUsuario: Int = 0,
    //se hace lo mismo con los demas atributos
    @ColumnInfo(name = Estructura.Usuario.NOMBRE)
    val nombreUsuario: String,

    @ColumnInfo(name = Estructura.Usuario.APELLIDOS)
    val apellidosUsuario: String,

    @ColumnInfo(name = Estructura.Usuario.INCORPORACION)
    val incorporacionUsuario: String,

    @ColumnInfo(name = Estructura.Usuario.EMAIL)
    val email: String
)