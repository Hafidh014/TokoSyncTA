package com.example.tokosync.data.model

/** Merepresentasikan transaksi pembelian dari backend. */
data class Purchase(
    val id: Int,
    val no_transaksi: String?,
    val supplier_id: Int,
    val nama_supplier: String?,
    val tanggal: String?,
    val total: String?,
    val created_at: String?,
    val details: List<PurchaseDetail> = emptyList()
)

/** Merepresentasikan item produk dalam transaksi pembelian. */
data class PurchaseItem(
    val product_id: Int,
    val jumlah: Int,
    val harga_beli: Double
)

/** Merepresentasikan detail pembelian dari endpoint detail. */
data class PurchaseDetail(
    val id: Int,
    val product_id: Int,
    val nama_produk: String?,
    val jumlah: Int,
    val harga_beli: Double,
    val subtotal: Double?
)

/** Merepresentasikan request pembuatan transaksi pembelian. */
data class PurchaseRequest(
    val supplier_id: Int,
    val items: List<PurchaseItem>,
    val tanggal: String? = null
)
