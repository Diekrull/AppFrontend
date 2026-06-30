package com.gianfranco.appfrontend.data.remote.api

import com.gianfranco.appfrontend.data.remote.dto.CreateProgramRequestDto
import com.gianfranco.appfrontend.data.remote.dto.LoginRequestDto
import com.gianfranco.appfrontend.data.remote.dto.LoginResponseDto
import com.gianfranco.appfrontend.data.remote.dto.ProgramDto
import com.gianfranco.appfrontend.data.remote.dto.RegisterRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface AppDatabaseApi {
    @POST("v1/auth/register")
    suspend fun register(@Body request: RegisterRequestDto): Response<Unit>

    @POST("v1/auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<LoginResponseDto>

    @GET("v1/programs")
    suspend fun getPrograms(@Header("Authorization") authorization: String): Response<List<ProgramDto>>

    @POST("v1/programs")
    suspend fun createProgram(
        @Header("Authorization") authorization: String,
        @Body request: CreateProgramRequestDto
    ): Response<ProgramDto>
}
