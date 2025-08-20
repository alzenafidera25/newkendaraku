package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.newkendaraku.data.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(vm: MainViewModel, nav: NavController) {
    val user = vm.currentUser

    // Kalau belum login (shouldn't happen karena wajib login), lempar ke login
    LaunchedEffect(user) {
        if (user == null) {
            nav.navigate("login") {
                popUpTo("home") { inclusive = true }
                launchSingleTop = true
            }
        }
    }
    if (user == null) return

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Profil") }) }
    ) { inner ->
        Column(
            modifier = Modifier.padding(inner).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Filled.AccountCircle, contentDescription = null, modifier = Modifier.size(72.dp))
            Text("Username: $user", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    vm.logout()
                    nav.navigate("login") {
                        popUpTo("home") { inclusive = true }   // bersihkan Home dari back stack
                        launchSingleTop = true
                    }
                }
            ) { Text("Logout") }
        }
    }
}
