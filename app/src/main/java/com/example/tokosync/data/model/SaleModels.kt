package com.example.tokosync.data.model

/** Merepresentasikan transaksi penjualan dari backend. */
data class Sale(
    val id: Int,
    val no_transaksi: String?,
    val tanggal: String?,
    val total: String?,
    val metode_pembayaran: String?,
    val created_at: String? = null,
    val details: List<SaleDetail> = emptyList()
)

/** Merepresentasikan item produk dalam transaksi penjualan. */
data class SaleItem(
    val product_id: Int,
    val jumlah: Int,
    val harga_jual: Double = 0.0
)

