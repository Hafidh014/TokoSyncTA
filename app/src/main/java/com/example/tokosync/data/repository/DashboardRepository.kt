package com.example.tokosync.data.repository

import com.example.tokosync.data.model.Dashboard
import com.example.tokosync.data.remote.ApiService

/** Mengambil ringkasan statistik toko dari backend. */
class DashboardRepository(private val api: ApiService) {
    suspend fun getDashboard(): Result<Dashboard> = runCatching {
        val response = api.dashboard()
        response.data ?: error(response.message ?: "Data dashboard tidak tersedia")
    }
}
