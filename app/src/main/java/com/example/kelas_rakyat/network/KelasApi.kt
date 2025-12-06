package com.example.kelas_rakyat.network

import com.example.kelas_rakyat.model.Kelas
import com.example.kelas_rakyat.model.KelasRequest
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface KelasApi {
    @GET("api/kelas")
    fun getAllKelas(): Call<List<Kelas>>

    @GET("api/kelas/{id}")
    suspend fun getKelasById(@Path("id") id: Int): Kelas

    @POST("api/kelas")
    fun tambahKelas(@Body request: KelasRequest): Call<ResponseBody>

}
