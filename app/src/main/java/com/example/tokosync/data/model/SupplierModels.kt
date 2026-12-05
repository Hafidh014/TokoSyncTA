package com.example.tokosync.data.model

/** Merepresentasikan supplier yang diterima dari backend. */
data class Supplier(
    val id: Int,
    val nama_supplier: String,
    val alamat: String?,
    val no_telepon: String?
)

/** Merepresentasikan data yang dikirim saat membuat atau mengubah supplier. */
data class SupplierRequest(
    val nama_supplier: String,
    val alamat: String?,
    val no_telepon: String?
)
