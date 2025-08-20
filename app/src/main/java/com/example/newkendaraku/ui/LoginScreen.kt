package com.example.newkendaraku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.newkendaraku.data.MainViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person

@Composable
fun LoginScreen(
    vm: MainViewModel,
    nav: NavController
) {
    var mode by remember { mutableStateOf(AuthMode.Login) } // Login | Register

    // Login state
    var userOrEmail by remember { mutableStateOf("") }
    var loginPass by remember { mutableStateOf("") }

    // Register state
    var regUser by remember { mutableStateOf("") }
    var regEmail by remember { mutableStateOf("") }
    var regPass by remember { mutableStateOf("") }

    var error by remember { mutableStateOf<String?>(null) }
    val isLogin = mode == AuthMode.Login

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "KENDARAKU",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(16.dp))

            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
            ) {
                Column(Modifier.padding(20.dp)) {

                    // Toggle Login / Register
                    TabRow(selectedTabIndex = if (isLogin) 0 else 1) {
                        Tab(selected = isLogin, onClick = { mode = AuthMode.Login }, text = { Text("Login") })
                        Tab(selected = !isLogin, onClick = { mode = AuthMode.Register }, text = { Text("Register") })
                    }

                    Spacer(Modifier.height(16.dp))

                    if (isLogin) {
                        OutlinedTextField(
                            value = userOrEmail,
                            onValueChange = { userOrEmail = it },
                            label = { Text("Username / Email") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = loginPass,
                            onValueChange = { loginPass = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) }
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = {
                                error = when {
                                    userOrEmail.isBlank() -> "Isi username/email."
                                    loginPass.isBlank()   -> "Isi password."
                                    else -> null
                                }
                                if (error == null) {
                                    vm.loginAs(userOrEmail.trim())
                                    nav.navigate("home") {
                                        popUpTo("login") { inclusive = true } // bersihkan login dari back stack
                                        launchSingleTop = true
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Login") }
                    } else {
                        OutlinedTextField(
                            value = regUser, onValueChange = { regUser = it },
                            label = { Text("Username") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = regEmail, onValueChange = { regEmail = it },
                            label = { Text("Email") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) }
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = regPass, onValueChange = { regPass = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) }
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = {
                                error = when {
                                    regUser.isBlank()  -> "Username wajib."
                                    regEmail.isBlank() -> "Email wajib."
                                    regPass.isBlank()  -> "Password wajib."
                                    else -> null
                                }
                                if (error == null) {
                                    // anggap register sukses → auto-login
                                    vm.loginAs(regUser.trim())
                                    nav.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Register") }
                    }

                    error?.let {
                        Spacer(Modifier.height(10.dp))
                        Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

private enum class AuthMode { Login, Register }
