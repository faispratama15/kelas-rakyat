package com.example.kelas_rakyat.ui_pelajar

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kelas_rakyat.model.User
import com.example.kelas_rakyat.network.RetrofitClient
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(navController: NavController, paddingValues: PaddingValues) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var userData by remember { mutableStateOf<User?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // 🔹 Ambil user_id dari SharedPreferences
    val sharedPref = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
    val userId = sharedPref.getString("user_id", null)

    println("🔍 [DEBUG] user_id = $userId")

    // 🔹 Panggil API
    LaunchedEffect(Unit) {
        if (!userId.isNullOrEmpty()) {
            scope.launch {
                try {
                    val response = RetrofitClient.instance.getUserById(userId)
                    println("🔍 RESPONSE CODE: ${response.code()}")
                    println("🔍 RESPONSE BODY: ${response.body()}")

                    if (response.isSuccessful) {
                        val userResponse = response.body()
                        userData = userResponse?.user
                        println("✅ USER DATA: ${userResponse?.user}")
                    } else {
                        println("❌ Gagal memuat user: ${response.errorBody()?.string()}")
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    isLoading = false
                }
            }
        } else {
            println("⚠️ user_id tidak ditemukan di SharedPreferences.")
            isLoading = false
        }
    }

    // 🔹 Tampilan Loading
    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Color(0xFF4B7F6A))
        }
        return
    }

    // 🔹 Tampilan Data User
    userData?.let { user ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🔹 Foto Profil (gunakan default kalau null)
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4B7F6A)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Foto Profil",
                    tint = Color.White,
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            // 🔹 Nama & Email (tangani null)
            Text(
                text = user.nama ?: "Nama tidak tersedia",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2C3E50)
            )

            Text(
                text = user.email ?: "Email tidak tersedia",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(28.dp))

            // 🔹 Menu Profil
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = MaterialTheme.shapes.medium)
                    .padding(horizontal = 8.dp)
            ) {
                ProfileMenuItem(
                    icon = Icons.Default.Edit,
                    title = "Edit Profil",
                    onClick = { navController.navigate("editProfile") }
                )
                Divider()
                ProfileMenuItem(
                    icon = Icons.Default.Settings,
                    title = "Pengaturan",
                    onClick = { /* TODO */ }
                )
                Divider()
                ProfileMenuItem(
                    icon = Icons.Default.ExitToApp,
                    title = "Keluar",
                    onClick = {
                        sharedPref.edit().clear().apply()
                        navController.navigate("login") {
                            popUpTo("profile") { inclusive = true }
                        }
                    }
                )
            }
        }
    } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Gagal memuat data pengguna.", color = Color.Gray)
    }
}

@Composable
fun ProfileMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 16.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color(0xFF4B7F6A),
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontSize = 16.sp, color = Color(0xFF2C3E50))
    }
}
