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

/** Merepresentasikan detail penjualan dari endpoint detail. */
data class SaleDetail(
    val id: Int,
    val product_id: Int,
    val nama_produk: String?,
    val jumlah: Int,
    val harga_jual: Double,
    val subtotal: Double?
)

/** Merepresentasikan request pembuatan transaksi penjualan. */
data class SaleRequest(
    val metode_pembayaran: String,
    val items: List<SaleItem>,
    val tanggal: String? = null
)
