package com.example.tokosync.data.remote

import android.content.Context
import com.example.tokosync.BuildConfig
import com.example.tokosync.data.local.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/** Menambahkan access token pada setiap request yang membutuhkan autentikasi. */
class AuthInterceptor(private val tokens: TokenManager) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { tokens.accessToken.first() }
        val request = chain.request().newBuilder().apply {
            if (!token.isNullOrBlank()) {
                addHeader("Authorization", "Bearer $token")
            }
        }.build()
        return chain.proceed(request)
    }
}

/** Memperbarui access token ketika server mengembalikan status 401. */
class TokenAuthenticator(
    private val tokens: TokenManager,
    private val refreshApi: () -> ApiService
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        if (responseCount(response) >= 2) return null
        val refreshToken = runBlocking { tokens.refreshToken() } ?: run {
            runBlocking { tokens.clear() }
            return null
        }
        val refreshed = runCatching {
            runBlocking {
                refreshApi().refresh(
                    com.example.tokosync.data.model.RefreshRequest(
                        refreshToken
                    )
                )
            }
        }.getOrNull()?.data ?: run {
            runBlocking { tokens.clear() }
            return null
        }
        runBlocking { tokens.save(refreshed.accessToken, refreshed.refreshToken) }
        return response.request.newBuilder()
            .header("Authorization", "Bearer ${refreshed.accessToken}")
            .build()
    }

    /** Mencegah autentikasi mencoba refresh token tanpa batas. */
    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}

