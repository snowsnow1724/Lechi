package com.example.lechi

import java.util.UUID

/**
 * DataClass: Modelo de datos que representa un producto de leche.
 * Se añadió un campo 'id' único para evitar que registros con datos idénticos
 * se confundan entre sí al momento de eliminar o actualizar.
 */
data class DataClass(
    val id: String = UUID.randomUUID().toString(), // Genera un identificador único universal (UUID) automáticamente
    val marca: String,
    val pais: String,
    val empresa: String,
    val telefono: String,
    val tipo: String,
    val nivel: String,
    val intensidad: String,
    val presentacion: String,
    val peso: String,
    val precio: String
)
