package com.example.tokosync.data.model

/** Merepresentasikan satu catatan riwayat transaksi. */
data class HistoryItem(
    val id: Int,
    val type: String,
    val tanggal: String?,
    val total: String?,
    val description: String?,
    val payment_method: String?
)

