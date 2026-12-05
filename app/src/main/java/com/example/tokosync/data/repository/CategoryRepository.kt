package com.example.tokosync.data.repository

import com.example.tokosync.data.model.ApiResponse
import com.example.tokosync.data.model.Category
import com.example.tokosync.data.model.CategoryRequest
import com.example.tokosync.data.remote.ApiService

/** Repository untuk mengelola komunikasi data kategori dengan backend. */
class CategoryRepository(private val api: ApiService) {
    /** Mengambil seluruh kategori dari backend. */
    suspend fun getCategories(): Result<List<Category>> = runCatching {
        api.categories().data ?: emptyList()
    }

    /** Membuat kategori baru pada backend. */
    suspend fun createCategory(request: CategoryRequest): Result<Category> = runCatching {
        api.createCategory(request).data ?: error("Kategori gagal dibuat")
    }

    /** Mengubah data kategori berdasarkan ID. */
    suspend fun updateCategory(id: Int, request: CategoryRequest): Result<Category> = runCatching {
        api.updateCategory(id, request).data ?: error("Kategori gagal diubah")
    }

    /** Menghapus kategori berdasarkan ID. */
    suspend fun deleteCategory(id: Int): Result<ApiResponse<Unit>> = runCatching {
        api.deleteCategory(id)
    }
}
