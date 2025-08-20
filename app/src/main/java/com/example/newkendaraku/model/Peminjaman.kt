package com.example.newkendaraku.model

data class Peminjaman(
    val id: Int,
    val namaPeminjam: String,
    val kendaraanId: Int,
    val kendaraanNama: String,
    val tanggalPinjam: String,
    val tanggalKembali: String,
    var dikembalikan: Boolean = false
)
