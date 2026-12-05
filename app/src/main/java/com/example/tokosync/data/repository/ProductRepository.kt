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


}
