package com.example.tokosync.data.repository

import com.example.tokosync.data.model.Sale
import com.example.tokosync.data.model.SaleRequest
import com.example.tokosync.data.remote.ApiService

/** Repository untuk mengelola transaksi penjualan melalui REST API. */
class SaleRepository(private val api: ApiService) {
    /** Mengambil daftar transaksi penjualan. */
    suspend fun getSales(): Result<List<Sale>> = runCatching {
        api.sales().data ?: emptyList()
    }

    /** Membuat transaksi penjualan baru. */
    suspend fun createSale(request: SaleRequest): Result<Sale> = runCatching {
        api.createSale(request).data ?: error("Penjualan gagal disimpan")
    }

    /** Mengambil detail transaksi penjualan. */
    suspend fun getSale(id: Int): Result<Sale> = runCatching {
        api.sale(id).data ?: error("Detail penjualan tidak ditemukan")
    }

}
