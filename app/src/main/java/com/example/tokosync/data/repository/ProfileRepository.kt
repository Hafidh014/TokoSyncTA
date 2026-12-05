package com.example.tokosync.data.repository

import com.example.tokosync.data.model.User
import com.example.tokosync.data.remote.ApiService

/** Repository yang menyediakan data profil pengguna dari backend. */
class ProfileRepository(private val api: ApiService) {
    /** Mengambil profil pengguna yang sedang login. */
    suspend fun getProfile(): Result<User> = runCatching {
        api.me().data ?: error("Profil tidak tersedia")
    }

}
