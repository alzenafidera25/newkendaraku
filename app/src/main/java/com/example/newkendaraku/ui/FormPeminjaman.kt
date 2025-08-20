package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newkendaraku.model.Kendaraan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormPeminjaman(
    kendaraanTersedia: List<Kendaraan>,
    onSubmit: (nama: String, kendaraanId: Int, tPinjam: String, tKembali: String) -> Boolean,
    onSuccess: () -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var openDrop by remember { mutableStateOf(false) }
    var selected: Kendaraan? by remember { mutableStateOf(null) }
    var tPinjam by remember { mutableStateOf("") }
    var tKembali by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var showSuccess by remember { mutableStateOf(false) }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Peminjam") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = openDrop,
            onExpandedChange = { openDrop = !openDrop }
        ) {
            OutlinedTextField(
                value = selected?.nama ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Pilih Kendaraan") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = openDrop) },
                modifier = Modifier
                    .menuAnchor(
                        type = MenuAnchorType.PrimaryNotEditable,
                        enabled = true
                    )
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = openDrop,
                onDismissRequest = { openDrop = false }
            ) {
                kendaraanTersedia.forEach { k ->
                    DropdownMenuItem(
                        text = { Text(k.nama) },
                        onClick = { selected = k; openDrop = false }
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = tPinjam,
            onValueChange = { tPinjam = it },
            label = { Text("Tanggal Pinjam (yyyy-mm-dd)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = tKembali,
            onValueChange = { tKembali = it },
            label = { Text("Tanggal Kembali (yyyy-mm-dd)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                errorMsg = when {
                    nama.isBlank() -> "Nama wajib."
                    selected == null -> "Pilih kendaraan."
                    tPinjam.isBlank() || tKembali.isBlank() -> "Tanggal belum lengkap."
                    else -> null
                }
                if (errorMsg == null) {
                    val ok = onSubmit(nama, selected!!.id, tPinjam, tKembali)
                    if (ok) showSuccess = true else errorMsg = "Gagal menyimpan."
                }
            },
            enabled = kendaraanTersedia.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Simpan") }

        errorMsg?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }

    if (showSuccess) {
        AlertDialog(
            onDismissRequest = { showSuccess = false; onSuccess() },
            title = { Text("Berhasil Disimpan") },
            text = { Text("Data peminjaman berhasil disimpan.") },
            confirmButton = {
                TextButton(onClick = { showSuccess = false; onSuccess() }) { Text("OK") }
            }
        )
    }
}
