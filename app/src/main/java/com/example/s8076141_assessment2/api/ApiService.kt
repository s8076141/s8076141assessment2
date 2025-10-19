package com.example.s8076141_assessment2.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Headers

interface ApiService {
    @POST("/footscray/auth")
    @Headers("Content-Type: application/json")
    suspend fun loginFootscray(@Body request: String): retrofit2.Response<String>
    @GET("/dashboard/{keypass}")
    suspend fun getDashboard(@Path("keypass") keypass: String): retrofit2.Response<String>
}

