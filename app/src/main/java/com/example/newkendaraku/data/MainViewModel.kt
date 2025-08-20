package com.example.newkendaraku.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.newkendaraku.model.Kendaraan
import com.example.newkendaraku.model.Peminjaman

class MainViewModel : ViewModel() {
    private val repo = FakeRepo()

    // === AUTH / USER STATE ===
    // null = belum login
    var currentUser by mutableStateOf<String?>(null)
        private set

    fun loginAs(name: String) { currentUser = name }
    fun logout() { currentUser = null }

    // === DATA STATE (sama seperti punyamu) ===
    val kendaraan: SnapshotStateList<Kendaraan> =
        mutableStateListOf<Kendaraan>().apply { addAll(repo.kendaraan) }

    val peminjaman: SnapshotStateList<Peminjaman> =
        mutableStateListOf<Peminjaman>().apply { addAll(repo.peminjaman) }

    private fun refresh() {
        kendaraan.clear(); kendaraan.addAll(repo.kendaraan)
        peminjaman.clear(); peminjaman.addAll(repo.peminjaman)
    }

    fun availableVehicles() = kendaraan.filter { it.tersedia == 1 }

    fun pinjam(nama: String, kendaraanId: Int, tPinjam: String, tKembali: String): Boolean {
        val ok = repo.pinjam(nama, kendaraanId, tPinjam, tKembali)
        if (ok) refresh()
        return ok
    }

    fun kembalikan(loanId: Int) { repo.kembalikan(loanId); refresh() }

    fun getKendaraan(id: Int): Kendaraan? = repo.getKendaraanById(id)
}
