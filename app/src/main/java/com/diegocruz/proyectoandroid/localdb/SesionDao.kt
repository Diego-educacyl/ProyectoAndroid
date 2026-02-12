package com.diegocruz.proyectoandroid.localdb

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
@Dao
//**se crea la clase sesionDAO con lo querys para las consultas,luego de crear la relaciones en usuarios data y la base de datos
interface SesionDao {

    @Insert
    fun nuevaSesion(user: SesionData)

    @Query("SELECT * FROM ${Estructura.Sesion.TABLE_NAME}")
    fun getEstadoSesion(): SesionData?

}