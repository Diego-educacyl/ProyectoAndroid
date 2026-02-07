package com.diegocruz.proyectoandroid.localdb

import androidx.room.Database
import androidx.room.RoomDatabase

//esta clase es el punto principal de acceso a la base de datos en room
//la utiliza para crear y gestionar la base de datos y conetar la operaciones definidas en dao

//indica que esta clase define la base de datos
@Database(
    //entities es un parametro, llama a la data class UsuariosData o a la entidad
    //que representa una tabla en room
    //se pone la version que debe cambiar cada vez qeu se hacen cambio en la DB
    //exportSchema, indica que la estructura de datos se exportara a un archivo para mantener un historial de esquem
    entities = [UsuariosData::class], version = 1, exportSchema = true
)

//AppDB hereda de RoomDatabase, que es una clase base para la bases de datos de room
abstract class AppDB : RoomDatabase(){

    //Metodo abstracto usuarioDao() para proporcionar instancias de acceso a la base de datos
    //que implementa las operaciones definidas en dao

    abstract fun usuarioDao(): UsuarioDao

}
