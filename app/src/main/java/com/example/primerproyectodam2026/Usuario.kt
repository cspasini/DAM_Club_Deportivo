package com.example.primerproyectodam2026

data class Usuario (
    val idUsuario: Int = 0,
    val username: String,
    val password: String,
    val idPersona: Int?,
    val rol: String
)