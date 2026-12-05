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

