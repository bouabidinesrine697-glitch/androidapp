package com.example.myapplication1

data class LoginRequest(
    val email:    String,
    val password: String
)

data class LoginResponse(
    val refresh: String,
    val access:  String,
    val user:    UserData
)

data class UserData(
    val id:         Int,
    val username:   String,
    val email:      String,
    val first_name: String,
    val last_name:  String
)
data class Trottinette(
    val id: Int,
    val QR_code: String,
    val model: String,
    val status: String,
    val price_per_minute: Double?,
    val battery: Int,
    val latitude: Double?,
    val longitude: Double?
)
data class StationDisp(
    val id: Int,
    val nom: String,
    val longitude: Double,
    val latitude: Double,
    val nombre_total: Int,
    val nombre_disponibles: Int,
    val trottinettes: List<Trottinette> = emptyList()
)
