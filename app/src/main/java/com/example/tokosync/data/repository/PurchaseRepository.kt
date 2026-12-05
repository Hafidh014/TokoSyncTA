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

    /** Membuat transaksi pembelian baru. */
    suspend fun createPurchase(request: PurchaseRequest): Result<Purchase> = runCatching {
        api.createPurchase(request).data ?: error("Pembelian gagal disimpan")
    }

    /** Mengambil detail transaksi pembelian. */
    suspend fun getPurchase(id: Int): Result<Purchase> = runCatching {
        api.purchase(id).data ?: error("Detail pembelian tidak ditemukan")
    }

    /** Mengubah transaksi pembelian. */
    suspend fun updatePurchase(id: Int, request: PurchaseRequest): Result<Purchase> = runCatching {
        api.updatePurchase(id, request).data ?: error("Pembelian gagal diubah")
    }

    /** Menghapus transaksi pembelian berdasarkan ID. */
    suspend fun deletePurchase(id: Int): Result<Unit> = runCatching {
        api.deletePurchase(id)
    }.map { }
}
