package com.example.tokosync.data.repository

import com.example.tokosync.data.local.TokenManager
import com.example.tokosync.data.model.LoginRequest
import com.example.tokosync.data.model.RegisterRequest
import com.example.tokosync.data.remote.ApiService
import org.json.JSONObject
import retrofit2.HttpException

/** Repository untuk mengelola autentikasi pengguna dengan backend. */
class AuthRepository(
    private val api: ApiService,
    private val tokens: TokenManager
) {

}
