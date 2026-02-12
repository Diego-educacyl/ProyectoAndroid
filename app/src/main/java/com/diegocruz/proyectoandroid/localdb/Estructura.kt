package com.diegocruz.proyectoandroid.localdb

//clase contenedora de constantes donde se definen objetos usados par ala configuracion de la DB
//almacenara la estructura de la DB, evitando que cada archivo se escriba manualmente
class Estructura {

    //Base de datos
    object DB {
        //nombre de la base de datos, creacion deun archivo con ese nombre
        const val NAME = "DBUsuario.db"
    }


    //Tabla 1: Usuario
    object Usuario {
        //NOMBRE DE LA TABLA
        const val TABLE_NAME = "USUARIOS"

        //nombre atributos
        const val IDUSUARIO = "idUsuario"
        const val NOMBRE = "nombreUsuario"
        const val APELLIDOS = "apellidosUsuario"
        const val INCORPORACION = "incorporacionUsuario"
        const val EMAIL = "email"

        const val GENERO = "genero"
    }

    //Tabla 2: Sesion
    //luego de realizar la conexion a firebase y de actualizar el formulario, se creara la tabla de sesiones
    object Sesion {
        const val TABLE_NAME = "SESIONES"
        const val IDSESION = "idSesion"
        const val IDUSUARIO = "idUsuario"
        const val FECHA_INICIO = "fechaInicio"
    }

    object Amistad {
        const val TABLE_NAME = "AMISTADES"
        const val IDAMISTAD = "idAmistad"
        const val IDUSUARIO1 = "idUsuario1"
        const val IDUSUARIO2 = "idUsuario2"
    }
}