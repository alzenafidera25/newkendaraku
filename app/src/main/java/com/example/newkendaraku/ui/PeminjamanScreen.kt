package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newkendaraku.model.Peminjaman

@Composable
fun PeminjamanScreen(
    data: List<Peminjaman>,
    onReturn: (loanId: Int) -> Unit
) {
    LazyColumn(Modifier.fillMaxSize().padding(12.dp)) {
        items(data) { p ->
            ElevatedCard(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("${p.kendaraanNama} • ${p.namaPeminjam}", style = MaterialTheme.typography.titleMedium)
                    Text("Pinjam: ${p.tanggalPinjam}  |  Kembali: ${p.tanggalKembali}")
                    Spacer(Modifier.height(8.dp))
                    Row {
                        AssistChip(onClick = {}, label = { Text(if (p.dikembalikan) "Selesai" else "Berjalan") })
                        Spacer(Modifier.width(8.dp))
                        Button(onClick = { onReturn(p.id) }, enabled = !p.dikembalikan) { Text("Kembalikan") }
                    }
                }
            }
        }
    }
}
