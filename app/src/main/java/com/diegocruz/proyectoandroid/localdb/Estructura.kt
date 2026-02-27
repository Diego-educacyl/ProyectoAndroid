package com.diegocruz.proyectoandroid.localdb


class Estructura {

    object DB {

        const val NAME = "DBUsuario.db"
    }

    object Usuario {
        const val TABLE_NAME = "USUARIOS"
        const val IDUSUARIO = "idUsuario"
        const val NOMBRE = "nombreUsuario"
        const val APELLIDOS = "apellidosUsuario"
        const val INCORPORACION = "incorporacionUsuario"
        const val EMAIL = "email"
        const val GENERO = "genero"
    }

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