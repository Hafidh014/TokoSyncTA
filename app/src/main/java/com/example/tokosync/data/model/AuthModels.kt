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

/** Merepresentasikan data token hasil login atau refresh. */
data class LoginData(
    val accessToken: String,
    val refreshToken: String,
    val user: User
)

/** Merepresentasikan token refresh yang dikirim ke backend. */
data class RefreshRequest(
    val refreshToken: String
)

/** Merepresentasikan data yang dikirim saat registrasi pengguna. */
data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String
)
