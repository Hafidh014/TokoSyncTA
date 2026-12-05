package com.example.tokosync.data.model

/** Merepresentasikan satu catatan riwayat transaksi. */
data class HistoryItem(
    val id: Int,
    val type: String,
    val tanggal: String?,
    val total: String?,
    val description: String?,
    val payment_method: String?
)

/** Merepresentasikan ringkasan laporan penjualan. */
data class SalesReport(val summary: SalesSummary, val transactions: List<SalesReportItem>)
data class SalesSummary(val jumlah_transaksi: Int, val total_penjualan: Double)
data class SalesReportItem(
    val id: Int,
    val tanggal: String?,
    val total: String?,
    val metode_pembayaran: String?
)

/** Merepresentasikan ringkasan laporan pembelian. */
data class PurchasesReport(
    val summary: PurchasesSummary,
    val transactions: List<PurchaseReportItem>
)

data class PurchasesSummary(val jumlah_transaksi: Int, val total_pembelian: Double)
data class PurchaseReportItem(
    val id: Int,
    val tanggal: String?,
    val total: String?,
    val nama_supplier: String?
)

/** Merepresentasikan laporan keuntungan toko. */
data class ProfitReport(val pendapatan: Double, val modal: Double, val keuntungan: Double)
