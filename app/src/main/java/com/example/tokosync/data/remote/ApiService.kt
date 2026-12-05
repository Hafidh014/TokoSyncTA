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


}
