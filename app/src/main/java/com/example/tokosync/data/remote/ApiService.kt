package com.example.tokosync.data.remote

import com.example.tokosync.data.model.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.PATCH
import retrofit2.http.Multipart
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Part
import retrofit2.http.Query

/** Mendefinisikan seluruh endpoint REST yang digunakan aplikasi Android. */
interface ApiService {
    /** Mengirim kredensial pengguna untuk proses login. */
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginData>

    /** Membuat akun pengguna baru. */
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): ApiResponse<User>
    @POST("auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): ApiResponse<LoginData>
    @GET("auth/me")
    suspend fun me(): ApiResponse<User>
    @GET("dashboard")
    suspend fun dashboard(): ApiResponse<Dashboard>

    /** Mengambil riwayat transaksi. */
    @GET("history")
    suspend fun history(
        @Query("type") type: String = "all",
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): ApiResponse<List<HistoryItem>>

    /** Mengambil laporan penjualan. */
    @GET("reports/sales")
    suspend fun salesReport(
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): ApiResponse<SalesReport>

    /** Mengambil laporan pembelian. */
    @GET("reports/purchases")
    suspend fun purchasesReport(
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): ApiResponse<PurchasesReport>

    /** Mengambil laporan keuntungan. */
    @GET("reports/profit")
    suspend fun profitReport(
        @Query("start_date") startDate: String? = null,
        @Query("end_date") endDate: String? = null
    ): ApiResponse<ProfitReport>

    @GET("categories")
    suspend fun categories(): ApiResponse<List<Category>>
    @POST("categories")
    suspend fun createCategory(@Body request: CategoryRequest): ApiResponse<Category>
    @PUT("categories/{id}")
    suspend fun updateCategory(
        @Path("id") id: Int,
        @Body request: CategoryRequest
    ): ApiResponse<Category>

    @DELETE("categories/{id}")
    suspend fun deleteCategory(@Path("id") id: Int): ApiResponse<Unit>

    /** Mengambil seluruh produk. */
    @GET("products")
    suspend fun products(): ApiResponse<List<Product>>

    /** Membuat produk baru. */
    @POST("products")
    suspend fun createProduct(@Body request: ProductRequest): ApiResponse<Product>

    /** Mengubah produk berdasarkan ID. */
    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body request: ProductRequest
    ): ApiResponse<Product>

    /** Menghapus produk berdasarkan ID. */
    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): ApiResponse<Unit>

    /** Mengunggah foto produk menggunakan multipart form-data. */
    @Multipart
    @POST("products/{id}/photo")
    suspend fun uploadProductPhoto(
        @Path("id") id: Int,
        @Part foto: MultipartBody.Part
    ): ApiResponse<Product>

    /** Mengambil seluruh supplier. */
    @GET("suppliers")
    suspend fun suppliers(): ApiResponse<List<Supplier>>

    /** Membuat supplier baru. */
    @POST("suppliers")
    suspend fun createSupplier(@Body request: SupplierRequest): ApiResponse<Supplier>

    /** Mengubah supplier berdasarkan ID. */
    @PUT("suppliers/{id}")
    suspend fun updateSupplier(
        @Path("id") id: Int,
        @Body request: SupplierRequest
    ): ApiResponse<Supplier>

    /** Menghapus supplier berdasarkan ID. */
    @DELETE("suppliers/{id}")
    suspend fun deleteSupplier(@Path("id") id: Int): ApiResponse<Unit>

    /** Mengambil seluruh transaksi pembelian. */
    @GET("purchases")
    suspend fun purchases(): ApiResponse<List<Purchase>>

    /** Membuat transaksi pembelian baru. */
    @POST("purchases")
    suspend fun createPurchase(@Body request: PurchaseRequest): ApiResponse<Purchase>

    /** Mengambil detail pembelian berdasarkan ID. */
    @GET("purchases/{id}")
    suspend fun purchase(@Path("id") id: Int): ApiResponse<Purchase>

    /** Mengubah transaksi pembelian berdasarkan ID. */
    @PUT("purchases/{id}")
    suspend fun updatePurchase(
        @Path("id") id: Int,
        @Body request: PurchaseRequest
    ): ApiResponse<Purchase>

    /** Menghapus transaksi pembelian berdasarkan ID. */
    @DELETE("purchases/{id}")
    suspend fun deletePurchase(@Path("id") id: Int): ApiResponse<Unit>

    /** Mengambil seluruh transaksi penjualan. */
    @GET("sales")
    suspend fun sales(): ApiResponse<List<Sale>>

    /** Membuat transaksi penjualan baru. */
    @POST("sales")
    suspend fun createSale(@Body request: SaleRequest): ApiResponse<Sale>

    /** Mengambil detail penjualan berdasarkan ID. */
    @GET("sales/{id}")
    suspend fun sale(@Path("id") id: Int): ApiResponse<Sale>

    /** Mengubah transaksi penjualan berdasarkan ID. */
    @PUT("sales/{id}")
    suspend fun updateSale(@Path("id") id: Int, @Body request: SaleRequest): ApiResponse<Sale>

    /** Menghapus transaksi penjualan berdasarkan ID. */
    @DELETE("sales/{id}")
    suspend fun deleteSale(@Path("id") id: Int): ApiResponse<Unit>
}
