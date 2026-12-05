package com.example.tokosync.data.repository

import com.example.tokosync.data.model.*
import com.example.tokosync.data.remote.ApiService

/** Mengambil riwayat dan laporan transaksi dari backend. */
class ReportRepository(private val api: ApiService) {
    suspend fun history(
        type: String,
        startDate: String? = null,
        endDate: String? = null
    ): Result<List<HistoryItem>> =
        runCatching { api.history(type, startDate, endDate).data ?: emptyList() }

    suspend fun sales(startDate: String? = null, endDate: String? = null): Result<SalesReport> =
        runCatching {
            api.salesReport(startDate, endDate).data ?: error("Laporan penjualan tidak tersedia")
        }

    suspend fun purchases(
        startDate: String? = null,
        endDate: String? = null
    ): Result<PurchasesReport> = runCatching {
        api.purchasesReport(startDate, endDate).data ?: error("Laporan pembelian tidak tersedia")
    }

    suspend fun profit(startDate: String? = null, endDate: String? = null): Result<ProfitReport> =
        runCatching {
            api.profitReport(startDate, endDate).data ?: error("Laporan keuntungan tidak tersedia")
        }
}
