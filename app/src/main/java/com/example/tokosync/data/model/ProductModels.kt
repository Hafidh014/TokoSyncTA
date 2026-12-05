package com.example.tokosync.data.model

/** Merepresentasikan produk yang diterima dari backend. */
data class Product(
    val id: Int,
    val category_id: Int,
    val nama_produk: String,
    val harga_beli: String,
    val harga_jual: String,
    val stok: Int,
    val foto: String?
)

