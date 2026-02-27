package com.diegocruz.proyectoandroid.localdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UsuarioDao {

    @Insert
    fun nuevoUsuario(usuarioData: UsuariosData)

    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME}")
    fun getListaUsuarios(): List<UsuariosData>

    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.EMAIL} = :email")
    fun getUnUser(email: String): UsuariosData?

    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.IDUSUARIO} = :idUsuario")
    fun getUser(idUsuario: Int): UsuariosData?

    @Update
    fun actualizarUsuario(usuarioData: UsuariosData)

    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.IDUSUARIO} != :idSesionActual")
    fun getListaUsuariosMY(idSesionActual: Int): List<UsuariosData>
}