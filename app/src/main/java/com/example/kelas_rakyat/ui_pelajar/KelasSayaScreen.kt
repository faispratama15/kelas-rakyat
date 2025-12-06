package com.example.kelas_rakyat.ui_pelajar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KelasSayaScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Kelas Saya", fontSize = 20.sp) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Daftar kelas yang sudah kamu ikuti akan muncul di sini.")
        }
    }
}
