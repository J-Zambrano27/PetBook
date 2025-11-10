package com.example.petbook.data

import kotlinx.serialization.Serializable

@Serializable
data class Pet(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val edad: Int
)