package com.example.bbddsimple


data class RegistroSalud(
    val id: String = "",
    val nombre: String = "",
    val animo: Int = 0,
    val estres: Int = 0,
    val horasSueno: Int = 0,
    val observacion: String = ""
)