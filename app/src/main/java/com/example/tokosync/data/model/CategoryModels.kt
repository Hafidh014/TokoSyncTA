package com.example.tokosync.data.model

/** Merepresentasikan data kategori yang diterima dari backend. */
data class Category(
    val id: Int,
    val nama_kategori: String,
    val deskripsi: String?
)

