package com.example.kelas_rakyat.network

import UpdateUserRequest
import com.example.kelas_rakyat.model.LoginRequest
import com.example.kelas_rakyat.model.LoginResponse
import com.example.kelas_rakyat.model.User
import com.example.kelas_rakyat.model.UserResponse
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface UserApi {
    @POST("api/users")
    fun registerUser(@Body user: User): Call<User>
    @GET("api/users/{id}")
    suspend fun getUserById(@Path("id") id: String): Response<UserResponse>
    @POST("api/login")
    fun loginUser(@Body request: LoginRequest): Call<LoginResponse>
    @PUT("api/users/{id}")
    fun updateUser(
        @Path("id") id: String,
        @Body request: UpdateUserRequest
    ): Call<ResponseBody>

}