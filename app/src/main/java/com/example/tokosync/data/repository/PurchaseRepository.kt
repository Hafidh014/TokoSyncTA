package com.example.tokosync.data.repository

import com.example.tokosync.data.model.Purchase
import com.example.tokosync.data.model.PurchaseRequest
import com.example.tokosync.data.remote.ApiService

/** Repository untuk mengelola transaksi pembelian melalui REST API. */
class PurchaseRepository(private val api: ApiService) {
    /** Mengambil daftar transaksi pembelian. */
    suspend fun getPurchases(): Result<List<Purchase>> = runCatching {
        api.purchases().data ?: emptyList()
    }

}
