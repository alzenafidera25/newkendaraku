package com.example.newkendaraku.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newkendaraku.data.MainViewModel

@Composable
fun AppNav(vm: MainViewModel) {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "login"     // WAJIB LOGIN DULU
    ) {
        composable("login") {
            // kalau sudah login, lompat ke home
            if (vm.currentUser != null) {
                LaunchedEffect(Unit) {
                    nav.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            } else {
                LoginScreen(vm, nav)
            }
        }

        composable("home") {
            // kalau belum login, balikkan ke login
            if (vm.currentUser == null) {
                LaunchedEffect(Unit) {
                    nav.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            } else {
                HomeScreen(vm, nav)
            }
        }

        composable("profile") {
            if (vm.currentUser == null) {
                LaunchedEffect(Unit) {
                    nav.navigate("login") {
                        popUpTo("profile") { inclusive = true }
                    }
                }
            } else {
                ProfileScreen(vm, nav)
            }
        }

        composable("detail/{id}") { backStack ->
            if (vm.currentUser == null) {
                LaunchedEffect(Unit) {
                    nav.navigate("login") {
                        popUpTo("detail/{id}") { inclusive = true }
                    }
                }
            } else {
                val id = backStack.arguments?.getString("id")?.toIntOrNull() ?: return@composable
                val item = vm.getKendaraan(id) ?: return@composable
                VehicleDetailScreen(kendaraan = item, onBack = { nav.popBackStack() })
            }
        }
    }
}
