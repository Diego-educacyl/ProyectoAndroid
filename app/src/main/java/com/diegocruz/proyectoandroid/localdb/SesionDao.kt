package com.diegocruz.proyectoandroid.localdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
@Dao
interface SesionDao {

    @Insert
    fun nuevaSesion(user: SesionData)

    @Query("SELECT * FROM ${Estructura.Sesion.TABLE_NAME}")
    fun getEstadoSesion(): SesionData?
}