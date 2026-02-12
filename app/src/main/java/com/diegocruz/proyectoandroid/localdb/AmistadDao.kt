package com.diegocruz.proyectoandroid.localdb

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AmistadDao {
    @Insert
    fun nuevaAmistad(amistadData: AmistadData)

    @Query("SELECT * FROM ${Estructura.Amistad.TABLE_NAME} WHERE ${Estructura.Amistad.IDUSUARIO1} != :idSesionActual")
     fun getAmistadUsuario(idSesionActual: Int): List<AmistadData>

     @Query("DELETE FROM ${Estructura.Amistad.TABLE_NAME} WHERE ${Estructura.Amistad.IDUSUARIO1} = :idUsuario1 AND ${Estructura.Amistad.IDUSUARIO2} = :idUsuario2")
     fun eliminarAmistad(idUsuario1: Int, idUsuario2: Int)
}
