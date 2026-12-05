package com.example.tokosync.data.model

/** Merepresentasikan data pengguna yang diterima dari backend. */
data class User(
    val id: Int,
    val nama: String,
    val email: String
)

/** Merepresentasikan kredensial yang dikirim saat login. */
data class LoginRequest(
    val email: String,
    val password: String
)

