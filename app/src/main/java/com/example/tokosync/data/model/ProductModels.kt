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

/** Merepresentasikan data yang dikirim saat membuat atau mengubah produk. */
data class ProductRequest(
    val category_id: Int,
    val nama_produk: String,
    val harga_beli: Double,
    val harga_jual: Double,
    val stok: Int
)
