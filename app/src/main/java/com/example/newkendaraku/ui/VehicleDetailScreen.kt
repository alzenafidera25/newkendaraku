package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newkendaraku.model.Kendaraan
import com.example.newkendaraku.util.BrandTopBar

@Composable
fun VehicleDetailScreen(
    kendaraan: Kendaraan,
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = { BrandTopBar(title = "Detail Kendaraan", onBack = onBack) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Nama: ${kendaraan.nama}", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Status: ${if (kendaraan.tersedia == 1) "Tersedia" else "Dipinjam"}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
