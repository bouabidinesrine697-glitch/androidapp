package com.example.myapplication1

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.GET

interface ApiService {

    @POST("accounts/login/")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
    @GET("trottinettes/TrottinetteList/")
    suspend fun getListtrottinettes(): Response<List<Trottinette>>
    @GET("zone/zones-disponible/")
    suspend fun getStations(): Response<List<StationDisp>>
}