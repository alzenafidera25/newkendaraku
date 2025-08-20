// model/Kendaraan.kt
package com.example.newkendaraku.model

data class Kendaraan(
    val id: Int,
    val nama: String,
    val tersedia: Int // 1 = tersedia, 0 = dipinjam
)
