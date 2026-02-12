package com.diegocruz.proyectoandroid.localdb

import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    //***se modifica luego de la creacion de la sessionDAo >> adicionado la clase sesiondata
    entities = [UsuariosData::class, SesionData::class, AmistadData::class], version = 4, exportSchema = true
    // Especifica que la base de datos contiene una tabla representada por la entidad UsuariosData.
    // Si tenemos más tablas en la base de datos, se ponen a continuación separadas por comas.
    // Establece la versión actual de la base de datos, necesaria para el manejo de migraciones y cambios.
    // Ir incrementando a medida que se va modificando para notificar y adaptar los cambios.
    // Indica que la estructura de la base de datos se exportará a un archivo para mantener un historial de esquemas.
)

//AppDB hereda de RoomDatabase, que es una clase base para la bases de datos de room
abstract class AppDB : RoomDatabase(){

    //Metodo abstracto usuarioDao() para proporcionar instancias de acceso a la base de datos
    //que implementa las operaciones definidas en dao

    abstract fun usuarioDao(): UsuarioDao
    // Métdo abstracto usuariosDao() para proporcionar
    // instancias de acceso a las operaciones definidas en la interfaz UsuarioDao.
    // Room genera la implementación automáticamente. Implementar este
    // métdo para proporcionar la instancia funcional de acceso a los datos.

    abstract fun sesionDao(): SesionDao
    // ***** Métdo abstracto sesionDao() para proporcionar instancias de acceso a las operaciones definidas
    // en la interfaz SesionDao. Room genera la implementación automáticamente.
    // Implementar este métdo para proporcionar la instancia funcional de acceso a los datos.

    abstract fun amistadDao(): AmistadDao

}
