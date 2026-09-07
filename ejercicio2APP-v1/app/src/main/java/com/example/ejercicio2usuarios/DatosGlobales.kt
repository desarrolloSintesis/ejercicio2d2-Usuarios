package com.example.ejercicio2usuarios

import java.io.Serializable

data class Usuario(
    val creador: String,
    val nombre: String,
    val usuario: String,
    val clave: String
) : Serializable

object DatosGlobales {
    val listaUsuarios = mutableListOf<Usuario>(
        Usuario("SISTEMA", "ADMINISTRADOR", "ADMIN", "ADMIN")
    )
}