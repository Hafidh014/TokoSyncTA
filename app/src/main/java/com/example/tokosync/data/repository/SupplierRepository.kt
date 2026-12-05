package com.example.tokosync.data.repository

import com.example.tokosync.data.model.Supplier
import com.example.tokosync.data.model.SupplierRequest
import com.example.tokosync.data.remote.ApiService

/** Repository untuk mengelola data supplier melalui REST API. */
class SupplierRepository(private val api: ApiService) {
    /** Mengambil seluruh supplier dari backend. */
    suspend fun getSuppliers(): Result<List<Supplier>> = runCatching {
        api.suppliers().data ?: emptyList()
    }

    /** Membuat supplier baru. */
    suspend fun createSupplier(request: SupplierRequest): Result<Supplier> = runCatching {
        api.createSupplier(request).data ?: error("Supplier gagal dibuat")
    }

    /** Mengubah supplier berdasarkan ID. */
    suspend fun updateSupplier(id: Int, request: SupplierRequest): Result<Supplier> = runCatching {
        api.updateSupplier(id, request).data ?: error("Supplier gagal diubah")
    }

    /** Menghapus supplier berdasarkan ID. */
    suspend fun deleteSupplier(id: Int): Result<Unit> = runCatching {
        api.deleteSupplier(id)
    }.map { }
}
