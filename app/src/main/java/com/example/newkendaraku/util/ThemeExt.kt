@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.newkendaraku.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/* ===== Brand Colors ===== */
val BrandPurple = Color(0xFF6C63FF)
val BrandBg     = Color(0xFFF7F4FF)
val CardBg      = Color(0xFFFFFFFF)
val Success     = Color(0xFF2E7D32)
val Warning     = Color(0xFFEF6C00)

/* ===== TopBar (center, optional back) ===== */
@Composable
fun BrandTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = BrandBg,
            titleContentColor = BrandPurple,
            navigationIconContentColor = BrandPurple,
            actionIconContentColor = BrandPurple
        )
    )
}

/* ===== TabRow branded ===== */
@Composable
fun BrandedTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    tabs: @Composable () -> Unit
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
        containerColor = BrandBg,
        contentColor = BrandPurple,
        indicator = { positions ->
            TabRowDefaults.Indicator(
                modifier = Modifier.tabIndicatorOffset(positions[selectedTabIndex]),
                height = 3.dp,
                color = BrandPurple
            )
        },
        tabs = tabs
    )
}

/* ===== Chip status ===== */
@Composable
fun StatusChip(tersedia: Boolean) {
    AssistChip(
        onClick = {},
        label = { Text(if (tersedia) "Tersedia" else "Dipinjam") },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (tersedia) Success.copy(alpha = .10f) else Warning.copy(alpha = .10f),
            labelColor = if (tersedia) Success else Warning
        )
    )
}
