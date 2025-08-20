package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.newkendaraku.data.MainViewModel
import com.example.newkendaraku.ui.components.AppHeader

@Composable
fun HomeScreen(
    vm: MainViewModel,
    nav: NavController
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }

    val username: String? = vm.currentUser
    val canGoBack = nav.previousBackStackEntry != null

    Scaffold(
        topBar = {
            Column {
                AppHeader(
                    username = username,
                    showBack = canGoBack,
                    onBack   = { nav.navigateUp() },
                    onLogin  = { nav.navigate("login") },
                    onProfile= { nav.navigate("profile") },
                    onLogout = {
                        vm.logout()
                        nav.navigate("login") {
                            popUpTo("home") { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
                if (username != null) {
                    Text(
                        text = "Welcome, $username",
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(start = 16.dp, bottom = 6.dp)
                    )
                }
                TabRow(selectedTabIndex = tab) {
                    Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Kendaraan") })
                    Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Peminjaman") })
                    Tab(selected = tab == 2, onClick = { tab = 2 }, text = { Text("Form Pinjam") })
                }
            }
        }
    ) { innerPadding ->
        // <<< PENTING: pakai padding dari Scaffold supaya konten tidak “naik”
        Box(Modifier.padding(innerPadding)) {
            HomeContent(
                tab = tab,
                padding = innerPadding, // nggak dipakai di bawah, tapi biarin kalau kamu butuh nanti
                vm = vm,
                nav = nav,
                onFormSuccess = { tab = 1 }
            )
        }
    }
}

@Composable
private fun HomeContent(
    tab: Int,
    padding: PaddingValues,   // disimpan kalau nanti butuh
    vm: MainViewModel,
    nav: NavController,
    onFormSuccess: () -> Unit
) {
    when (tab) {
        0 -> KendaraanScreen(
            list = vm.kendaraan,
            onClickItem = { item -> nav.navigate("detail/${item.id}") }
        )
        1 -> PeminjamanScreen(
            data = vm.peminjaman,
            onReturn = { loanId -> vm.kembalikan(loanId) }
        )
        2 -> FormPeminjaman(
            kendaraanTersedia = vm.availableVehicles(),
            onSubmit = { nama, kendaraanId, tPinjam, tKembali ->
                vm.pinjam(nama, kendaraanId, tPinjam, tKembali) // return Boolean
            },
            onSuccess = onFormSuccess   // setelah OK → pindah ke tab Peminjaman
        )
    }
}
