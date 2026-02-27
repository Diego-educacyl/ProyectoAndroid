package com.diegocruz.proyectoandroid.localdb

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = Estructura.Usuario.TABLE_NAME,
    indices = [Index(value = [Estructura.Usuario.EMAIL], unique = true)]
)
data class UsuariosData(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Estructura.Usuario.IDUSUARIO)
    val idUsuario: Int = 0,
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

@Entity(
    tableName = Estructura.Sesion.TABLE_NAME,
    foreignKeys = [ForeignKey(
        entity = UsuariosData::class,
        parentColumns = [Estructura.Usuario.IDUSUARIO],
        childColumns = [Estructura.Sesion.IDUSUARIO],
        onDelete = ForeignKey.CASCADE
    )]
)
data class SesionData(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = Estructura.Sesion.IDSESION)
    val idSesion: Int = 0,
    @ColumnInfo(name = Estructura.Sesion.IDUSUARIO)
    val idUsuario: Int,
    @ColumnInfo(name = Estructura.Sesion.FECHA_INICIO)
    val fechaInicio: String
)

@Entity(
    tableName = Estructura.Amistad.TABLE_NAME,
    primaryKeys = [Estructura.Amistad.IDUSUARIO1, Estructura.Amistad.IDUSUARIO2]
)
data class AmistadData(
    @ColumnInfo(name = Estructura.Amistad.IDUSUARIO1)
    val idUsuario1: Int,
    @ColumnInfo(name = Estructura.Amistad.IDUSUARIO2)
    val idUsuario2: Int
)
