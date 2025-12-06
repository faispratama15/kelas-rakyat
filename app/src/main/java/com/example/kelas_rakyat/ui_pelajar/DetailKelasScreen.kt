package com.example.kelas_rakyat.ui_pelajar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.kelas_rakyat.model.Kelas
import com.example.kelas_rakyat.network.RetrofitClient
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailKelasScreen(navController: NavController, kelasId: Int) {
    val scope = rememberCoroutineScope()
    var kelas by remember { mutableStateOf<Kelas?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Ambil data dari API
    LaunchedEffect(kelasId) {
        scope.launch {
            try {
                kelas = RetrofitClient.kelasInstance.getKelasById(kelasId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            finally {
                isLoading = false
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Kelas", fontSize = 20.sp, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4B7F6A),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { padding ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFF4B7F6A))
                }
            }

            kelas != null -> {
                val data = kelas!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(listOf(Color(0xFFB2D8B0), Color.White))
                        )
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    data.judul?.let { Text(it, fontSize = 24.sp, color = Color.Black) }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Status: ${data.status}", fontSize = 16.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(data.deskripsi ?: "Tidak ada deskripsi.", fontSize = 16.sp)
                }
            }

            else -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Kelas tidak ditemukan",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}