package com.example.kelas_rakyat.ui_pelajar

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kelas_rakyat.model.Kelas
import com.example.kelas_rakyat.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@Composable
fun HomePelajarScreen(navController: NavController, paddingValues: PaddingValues) {
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    // 🔹 Nama user dari SharedPreferences
    var namaUser by remember { mutableStateOf("Pelajar") }
    LaunchedEffect(Unit) {
        namaUser = sharedPreferences.getString("nama", "Pelajar") ?: "Pelajar"
    }

    // 🔹 Data kelas
    var semuaKelas by remember { mutableStateOf<List<Kelas>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // 🔹 Ambil data kelas dari API
    LaunchedEffect(Unit) {
        RetrofitClient.kelasInstance.getAllKelas().enqueue(object : Callback<List<Kelas>> {
            override fun onResponse(call: Call<List<Kelas>>, response: Response<List<Kelas>>) {
                semuaKelas = response.body() ?: emptyList()
                isLoading = false
            }

            override fun onFailure(call: Call<List<Kelas>>, t: Throwable) {
                isLoading = false
                t.printStackTrace()
            }
        })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .background(Brush.verticalGradient(listOf(Color(0xFFF3FDF7), Color.White)))
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        // 🔹 Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Halo, $namaUser 👋",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2C3E50)
                )
                Text(
                    text = "Mari lanjutkan perjalanan belajarmu!",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4B7F6A)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "User",
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Kursus Populer",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2C3E50)
        )

        Spacer(modifier = Modifier.height(14.dp))

        if (isLoading) {
            CircularProgressIndicator(color = Color(0xFF4B7F6A))
        } else if (semuaKelas.isEmpty()) {
            Text("Belum ada kelas aktif", color = Color.Gray)
        } else {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(semuaKelas) { kelas ->
                    Card(
                        modifier = Modifier
                            .width(240.dp)
                            .height(150.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(5.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = kelas.judul ?: "Tanpa Judul",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF2C3E50),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Text(
                                text = kelas.deskripsi ?: "Tidak ada deskripsi",
                                fontSize = 12.sp,
                                color = Color.DarkGray,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )


                            Button(
                                onClick = { navController.navigate("formdaftarkelas/${kelas.id}") },
                                modifier = Modifier.width(100.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B7F6A)),
                                shape = RoundedCornerShape(12.dp),
                                elevation = ButtonDefaults.buttonElevation(4.dp)
                            ) {
                                Text("Daftar", color = Color.White)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // 🔹 Tombol lihat semua kursus
        Button(
            onClick = { navController.navigate("courses") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B7F6A)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Lihat Semua Kursus", color = Color.White, fontSize = 16.sp)
                Spacer(Modifier.width(6.dp))
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 Tombol mode pengajar
        Button(
            onClick = { navController.navigate("homePengajar") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xD54D61D7)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text("Mode Pengajar", color = Color.White, fontSize = 16.sp)
        }
    }
}
