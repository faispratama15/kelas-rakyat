package com.example.kelas_rakyat.model

data class User(
    val id: Int? = null,
    val nama: String,
    val email: String,
    val password: String,
    val role: String = "user",
    val jenis_kelamin: String,
    val foto_profil: String? = null
)
