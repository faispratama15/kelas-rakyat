package com.example.kelas_rakyat.ui_pelajar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.kelas_rakyat.model.Pelajar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarPelajar(navController: NavController) {
    val listpelajar = listOf(
        Pelajar(1, "Fais", "fais@example.com", "Laki-laki", "https://randomuser.me/api/portraits/men/1.jpg"),
        Pelajar(2, "Zahra", "zahra@example.com", "Perempuan", "https://randomuser.me/api/portraits/women/1.jpg"),
        Pelajar(3, "Pipit", "pipit@example.com", "Perempuan", "https://randomuser.me/api/portraits/women/2.jpg"),
        Pelajar(4, "Rafi", "rafi@example.com", "Laki-laki", "https://randomuser.me/api/portraits/men/2.jpg"),
        Pelajar(5, "fadia", "nadia@example.com", "Perempuan", "https://randomuser.me/api/portraits/women/3.jpg")
    )

    var searchText by remember { mutableStateOf("") }

    val filteredList = listpelajar.filter {
        it.nama.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Daftar Pelajar",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4B7F6A),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFB2D8B0), Color.White)
                    )
                )
                .padding(16.dp)
        ) {
            // 🔍 Search Bar
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                },
                label = { Text("Cari Pelajar...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF4B7F6A),
                    unfocusedBorderColor = Color.Gray,
                    focusedLabelColor = Color(0xFF4B7F6A),
                    cursorColor = Color(0xFF4B7F6A)
                ),
                shape = RoundedCornerShape(12.dp)
            )

            // 📋 Daftar Pelajar
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredList) { pelajar ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // 🧑 Foto Profil
                            Image(
                                painter = rememberAsyncImagePainter(pelajar.fotoprofil),
                                contentDescription = "Foto Profil",
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            // 📄 Detail Pelajar
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp)
                            ) {
                                Text(
                                    text = pelajar.nama,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = pelajar.email,
                                    fontSize = 13.sp,
                                    color = Color.Gray,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Jenis Kelamin: ${pelajar.jeniskelamin}",
                                    fontSize = 12.sp,
                                    color = Color(0xFF4B7F6A)
                                )
                            }

                            // 🚫 Tombol Blacklist
                            Button(
                                onClick = {
                                    // TODO: Tambahkan aksi blacklist di sini
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFD32F2F),
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .height(36.dp)
                            ) {
                                Text(text = "Blacklist", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}