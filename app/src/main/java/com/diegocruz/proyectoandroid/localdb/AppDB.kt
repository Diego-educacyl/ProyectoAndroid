package com.diegocruz.proyectoandroid.localdb

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UsuariosData::class, SesionData::class, AmistadData::class], 
    version = 3,
    exportSchema = true
)
abstract class AppDB : RoomDatabase(){
    abstract fun usuarioDao(): UsuarioDao
    abstract fun sesionDao(): SesionDao
    abstract fun amistadDao(): AmistadDao
}
