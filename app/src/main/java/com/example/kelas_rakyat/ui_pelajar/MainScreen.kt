package com.example.kelas_rakyat

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kelas_rakyat.ui_pelajar.HomePelajarScreen
import com.example.kelas_rakyat.ui_pelajar.ProfileScreen

@Composable
fun MainScreen(navController: NavController) {
    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            // Header hijau melengkung
            Canvas(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                val width = size.width
                val height = size.height
                val path = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(0f, height * 0.4f)
                    quadraticBezierTo(width * 0.5f, height * 0.8f, width, height * 0.4f)
                    lineTo(width, 0f)
                    close()
                }
                drawPath(path, color = Color(0xFF4B7F6A))
            }

            // Judul di header
            Box(
                modifier = Modifier.fillMaxWidth().height(120.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (selectedIndex == 0) "Kelas Rakyat" else "Profil Saya",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Konten utama
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 110.dp)
                    .padding(padding)
            ) {
                when (selectedIndex) {
                    0 -> HomePelajarScreen(navController, paddingValues = padding)
                    1 -> ProfileScreen(navController, paddingValues = padding)
                }
            }
        }
    }
}
