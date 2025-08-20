package com.example.newkendaraku.ui.components

import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.runtime.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppHeader(
    username: String?,          // null = belum login
    showBack: Boolean,          // tampil tombol back
    onBack: () -> Unit,         // nav.navigateUp()
    onLogin: () -> Unit,        // nav.navigate("login")
    onProfile: () -> Unit,      // nav.navigate("profile")
    onLogout: () -> Unit        // vm.logout() + navigate("login")
) {
    var expanded by remember { mutableStateOf(false) }

    CenterAlignedTopAppBar(
        title = { Text("KENDARAKU") },
        navigationIcon = {
            if (showBack) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                }
            }
        },
        actions = {
            IconButton(onClick = { expanded = true }) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = if (username == null) "Login" else "Profil"
                )
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                if (username == null) {
                    DropdownMenuItem(
                        text = { Text("Login") },
                        onClick = { expanded = false; onLogin() }
                    )
                } else {
                    DropdownMenuItem(
                        text = { Text("Profile") },
                        onClick = { expanded = false; onProfile() }
                    )
                    DropdownMenuItem(
                        text = { Text("Logout") },
                        onClick = { expanded = false; onLogout() }
                    )
                }
            }
        }
    )
}
