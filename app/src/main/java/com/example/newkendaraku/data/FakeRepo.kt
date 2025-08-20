package com.example.newkendaraku.data

import com.example.newkendaraku.model.Kendaraan
import com.example.newkendaraku.model.Peminjaman

class FakeRepo {

    // 1 = tersedia, 0 = dipinjam
    private val _kendaraan = mutableListOf(
        Kendaraan(1, "Avanza Putih", 1),
        Kendaraan(2, "Beat 125", 1),
        Kendaraan(3, "Innova Zenix", 1),
        Kendaraan(4, "PCX 160", 1)
    )
    private val _peminjaman = mutableListOf<Peminjaman>()
    private var loanAutoId = 1

    val kendaraan: List<Kendaraan> get() = _kendaraan
    val peminjaman: List<Peminjaman> get() = _peminjaman

    fun pinjam(namaPeminjam: String, kendaraanId: Int, tglPinjam: String, tglKembali: String): Boolean {
        val k = _kendaraan.find { it.id == kendaraanId } ?: return false
        if (k.tersedia == 0) return false
        _peminjaman.add(
            Peminjaman(
                id = loanAutoId++,
                namaPeminjam = namaPeminjam,
                kendaraanId = k.id,
                kendaraanNama = k.nama,
                tanggalPinjam = tglPinjam,
                tanggalKembali = tglKembali,
                dikembalikan = false
            )
        )
        val idx = _kendaraan.indexOf(k)
        _kendaraan[idx] = k.copy(tersedia = 0)
        return true
    }

    fun kembalikan(loanId: Int) {
        val loan = _peminjaman.find { it.id == loanId } ?: return
        if (!loan.dikembalikan) {
            loan.dikembalikan = true
            val i = _kendaraan.indexOfFirst { it.id == loan.kendaraanId }
            if (i >= 0) _kendaraan[i] = _kendaraan[i].copy(tersedia = 1)
        }
    }

    fun getKendaraanById(id: Int): Kendaraan? = _kendaraan.find { it.id == id }
}
