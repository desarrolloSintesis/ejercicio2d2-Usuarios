package com.example.ejercicio2usuarios

import java.io.Serializable
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

data class Usuario(
    val creador: String,
    val nombre: String,
    val usuario: String,
    val clave: String,
    // Se ejecutan automáticamente al instanciar un Usuario sin estos parámetros
    val fecha: String = obtenerFechaSistema(),
    val hora: String = obtenerHoraSistema()
) : Serializable

object DatosGlobales {
    val listaUsuarios = mutableListOf<Usuario>(
        // Solo pasas los 4 campos requeridos.
        // La fecha y hora reales del sistema se calcularán e insertarán automáticamente.
        Usuario("SISTEMA", "ADMINISTRADOR", "ADMIN", "ADMIN")
    )
}

fun obtenerFechaSistema(): String {
    val fechaActual = LocalDate.now()
    val formato = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    return fechaActual.format(formato)
}

fun obtenerHoraSistema(): String {
    val horaActual = LocalTime.now()
    val formato = DateTimeFormatter.ofPattern("HH:mm:ss")
    return horaActual.format(formato)
}