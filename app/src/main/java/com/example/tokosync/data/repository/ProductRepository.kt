package com.example.tokosync.data.repository

import com.example.tokosync.data.model.Product
import com.example.tokosync.data.model.ProductRequest
import com.example.tokosync.data.remote.ApiService
import okhttp3.MultipartBody
import org.json.JSONObject
import retrofit2.HttpException

/** Repository untuk mengelola data produk melalui REST API. */
class ProductRepository(private val api: ApiService) {
    /** Mengambil seluruh produk. */
    suspend fun getProducts(): Result<List<Product>> = runCatching {
        api.products().data ?: emptyList()
    }

    /** Membuat produk baru. */
    suspend fun createProduct(request: ProductRequest): Result<Product> = runCatching {
        api.createProduct(request).data ?: error("Produk gagal dibuat")
    }

    /** Mengubah produk berdasarkan ID. */
    suspend fun updateProduct(id: Int, request: ProductRequest): Result<Product> = runCatching {
        api.updateProduct(id, request).data ?: error("Produk gagal diubah")
    }

    /** Mengunggah foto produk ke backend. */
    suspend fun uploadProductPhoto(id: Int, photo: MultipartBody.Part): Result<Product> =
        runCatching {
            try {
                api.uploadProductPhoto(id, photo).data ?: error("Foto produk gagal diunggah")
            } catch (exception: HttpException) {
                val message = exception.response()?.errorBody()?.string()?.let { body ->
                    runCatching { JSONObject(body).optString("message") }.getOrNull()
                }.orEmpty()
                error(message.ifBlank { "Foto produk gagal diunggah" })
            }
        }

    /** Menghapus produk berdasarkan ID. */
    suspend fun deleteProduct(id: Int): Result<Unit> = runCatching {
        api.deleteProduct(id)
    }.map { }
}
