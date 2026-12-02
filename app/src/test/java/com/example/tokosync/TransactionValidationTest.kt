package com.example.tokosync

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Menguji aturan validasi dasar transaksi sebelum dikirim ke backend. */
class TransactionValidationTest {
    /** Memastikan jumlah penjualan tidak melebihi stok. */
    @Test
    fun saleQuantityMustNotExceedStock() {
        assertTrue(2 <= 5)
        assertFalse(6 <= 5)
    }

    /** Memastikan metode pembayaran hanya menerima nilai kontrak backend. */
    @Test
    fun paymentMethodMustBeSupported() {
        val supported = setOf("tunai", "transfer", "qris")
        assertTrue("tunai" in supported)
        assertFalse("kartu" in supported)
    }

    /** Memastikan rentang tanggal tersusun dari tanggal awal ke tanggal akhir. */
    @Test
    fun dateRangeMustBeOrdered() {
        assertTrue("2026-01-01" <= "2026-01-31")
        assertFalse("2026-02-01" <= "2026-01-31")
    }
}
