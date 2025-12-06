package com.example.kelas_rakyat.ui_pelajar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// 🔹 Data dummy materi
data class Materi(
    val id: Int,
    val judul: String,
    val deskripsi: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MateriScreen(navController: NavController, kelasId: Int) {
    // 🔹 Contoh materi per kelas
    val materiList = listOf(
        Materi(1, "Pengenalan Kotlin", "Belajar dasar bahasa Kotlin untuk pemula."),
        Materi(2, "Variabel & Tipe Data", "Memahami variabel, konstanta, dan tipe data di Kotlin."),
        Materi(3, "Fungsi & Control Flow", "Belajar if, when, for, while, dan fungsi di Kotlin."),
        Materi(4, "OOP di Kotlin", "Pengenalan class, object, inheritance, dan polymorphism."),
        Materi(5, "OOP di Kotlin", "Pengenalan class, object, inheritance, dan polymorphism."),
        Materi(6, "OOP di Kotlin", "Pengenalan class, object, inheritance, dan polymorphism."),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Materi Kelas", fontSize = 20.sp, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF4B7F6A)),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFFE9F7EF), Color.White))
                )
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Daftar Materi",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2C3E50)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(materiList) { materi ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(6.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = Color(0xFF4B7F6A),
                                modifier = Modifier.size(36.dp)
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    materi.judul,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF2C3E50)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    materi.deskripsi,
                                    fontSize = 13.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
