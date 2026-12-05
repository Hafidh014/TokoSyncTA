package com.example.tokosync.data.model

data class Dashboard(
    val total_produk: Int = 0,
    val total_kategori: Int = 0,
    val total_stok: Int = 0,
    val total_penjualan: Double = 0.0,
    val total_pembelian: Double = 0.0,
    val pendapatan: Double = 0.0
)

data class ApiResponse<T>(val success: Boolean, val message: String? = null, val data: T? = null)

