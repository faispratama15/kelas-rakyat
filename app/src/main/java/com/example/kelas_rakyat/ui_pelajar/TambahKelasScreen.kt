package com.example.kelas_rakyat.ui_pelajar

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kelas_rakyat.model.Kelas
import com.example.kelas_rakyat.model.KelasRequest
import com.example.kelas_rakyat.network.RetrofitClient
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahKelasScreen(navController: NavController) {
    var judul by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Kelas", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF4B7F6A))
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFFB2D8B0), Color.White))
                )
                .padding(padding)
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = judul,
                    onValueChange = { judul = it },
                    label = { Text("Judul Kelas") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = deskripsi,
                    onValueChange = { deskripsi = it },
                    label = { Text("Deskripsi Kelas") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        if (judul.isNotEmpty() && deskripsi.isNotEmpty()) {
                            isLoading = true

                            // 🔍 Tambahkan baris debug ini
                            println("DEBUG => judul=$judul, deskripsi=$deskripsi, id_users=1")

                            val kelasRequest = KelasRequest(
                                judul = judul,
                                deskripsi = deskripsi,
                                id_users = 1
                            )

                            RetrofitClient.kelasInstance.tambahKelas(kelasRequest)
                                .enqueue(object : Callback<ResponseBody> {
                                    override fun onResponse(
                                        call: Call<ResponseBody>,
                                        response: Response<ResponseBody>
                                    ) {
                                        isLoading = false
                                        if (response.isSuccessful) {
                                            Toast.makeText(
                                                navController.context,
                                                "Kelas berhasil ditambahkan",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            navController.popBackStack()
                                        } else {
                                            Toast.makeText(
                                                navController.context,
                                                "Gagal menambahkan kelas (${response.code()})",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }

                                    override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                                        isLoading = false
                                        Toast.makeText(
                                            navController.context,
                                            "Error koneksi: ${t.message}",
                                            Toast.LENGTH_LONG
                                        ).show()

                                        // 🔍 Tambahkan baris debug ini juga
                                        t.printStackTrace()
                                    }
                                })
                        } else {
                            Toast.makeText(
                                navController.context,
                                "Judul dan Deskripsi harus diisi",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B7F6A))
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text("Simpan", color = Color.White, fontSize = 16.sp)
                    }
                }

            }
        }
    }
}
