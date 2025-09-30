package com.example.anotador

import java.util.UUID


//data class estan diseñados para ser modelos de datos
data class Tarea(
    val id: String = UUID.randomUUID().toString(),
    val titulo: String,
    val descripcion: String


)