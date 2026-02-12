package com.diegocruz.proyectoandroid.localdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

//creacion del acceso a la base de datos
//en esta interface definimos los querys que nos permiten
//leer,insertar, actualizar y eliminar datos de la base de datos
//los Dao encapsulan el acceso a DB, manteniedo el codigo modular y separado
//room generaautomaticamente la implementacion de la interfaz en timepo decompilacion
@Dao
interface UsuarioDao {
    // aqui va los querys con las operaciones que se quieren realizar

    //Insertar usuario, crea un sql tipo INSERT INTO usuarios (nombre de la tabla) VALUES (nuevoUsuairo)
    //nuevo usuario tiene valores de un usuario(usuarioData), que corresponden a las columnas de UsuariosData
    @Insert
    fun nuevoUsuario(usuarioData: UsuariosData)

    //en este caso es query no preestablecido entonces se debe escribir la instruccion
    //como select * from USUARIOS, obtengo lista de todos los usuario, estos seran almacenado en una lista

    //al llamar a getListaUsuario, ejecuta el comando y conviente cada fila en un objeto Usuario
    //devuelve una List<UsuarioData>
    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME}")
    fun getListaUsuarios(): List<UsuariosData>

    //leer un usuario especifico atravez del email-se utilizara en el incio de sesion
    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.EMAIL} = :email")
    fun getUnUser(email: String): UsuariosData?

    //el uso de ? hace que compruebe si el resultado es null antes de usarlo
    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.IDUSUARIO} = :idUsuario")
    fun getUser(idUsuario: Int): UsuariosData?

    @Update
    fun actualizarUsuario(usuarioData: UsuariosData)

    @Query("SELECT * FROM ${Estructura.Usuario.TABLE_NAME} WHERE ${Estructura.Usuario.IDUSUARIO} != :idSesionActual")
    fun getListaUsuariosMY(idSesionActual: Int): List<UsuariosData>
}