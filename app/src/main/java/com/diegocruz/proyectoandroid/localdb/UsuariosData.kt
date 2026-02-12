package com.diegocruz.proyectoandroid.localdb

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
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
    val email: String,

    @ColumnInfo(name = Estructura.Usuario.GENERO)
    val genero: String
)

//*****Luego de poner en estructura la tabla, ponemos la entity y la data class
//se aclara las reglas de la tabla
@Entity( // Marca la clase como una entidad que corresponde a una tabla en la BD, accediendo por el
// nombre. Además, se crea la clave foránea con foreignKeys.
    tableName = Estructura.Sesion.TABLE_NAME,
    foreignKeys = [ForeignKey(
        entity = UsuariosData::class,// Crea una relación entre esta tabla y otra llamada UsuarioData,
        // es decir, la clave foránea viene de la entidad (tabla) UsuarioData.
        parentColumns = [Estructura.Usuario.IDUSUARIO],// Define el campo de la tabla padre (UsuarioData) que será referenciado.
        childColumns = [Estructura.Sesion.IDUSUARIO],// Define el campo de esta entidad que contendrá la clave (clave foránea).
        onDelete = ForeignKey.CASCADE// Si se elimina un usuario en la tabla UsuarioData,
    // todas las sesiones relacionadas en la tabla de sesiones también se eliminarán automáticamente (borrado en cascada).
    )]
)

//se crea la clase de datos con el nombre el archivo actual
data class SesionData(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Estructura.Sesion.IDSESION)
    val idSesion: Int = 0,
    // Clave primaria autogenerada automáticamente, generando valores únicos incrementales.
    // El indicar que toma el valor 0 permite que cuando se cree un objeto,
    // no sea necesario asignar manualmente un valor.
    @ColumnInfo(name = Estructura.Sesion.IDUSUARIO)
    val idUsuario: Int,
    // Clave foránea hacia UsuariosData.idUsuario
    @ColumnInfo(name = Estructura.Sesion.FECHA_INICIO)
    val fechaInicio: String
)

@Entity(
    tableName = Estructura.Amistad.TABLE_NAME,
        foreignKeys = [ForeignKey(
        entity = UsuariosData::class,
        parentColumns = [Estructura.Usuario.IDUSUARIO],
        childColumns = [Estructura.Amistad.IDUSUARIO1],
            onDelete = ForeignKey.CASCADE
        )]
)

data class AmistadData(

    @ColumnInfo(name = Estructura.Amistad.IDUSUARIO1)
    val idUsuario1: Int,
    @ColumnInfo(name = Estructura.Amistad.IDUSUARIO2)
    val idUsuario2: Int,
    @PrimaryKey
    @ColumnInfo(name = Estructura.Amistad.IDAMISTAD)
    val idAmistad: Int = "$idUsuario1$idUsuario2".toInt()
)