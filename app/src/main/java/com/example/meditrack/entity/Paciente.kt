package com.example.meditrack.entity

data class Paciente(
    val id: Int,
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val presion: String,
    val comentarios: String,
    val fecha: String,
    val hora: String
)