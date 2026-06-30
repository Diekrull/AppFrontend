package com.gianfranco.appfrontend.di

import com.gianfranco.appfrontend.BuildConfig
import com.gianfranco.appfrontend.data.remote.api.AppDatabaseApi
import com.gianfranco.appfrontend.data.repository.AuthRepositoryImpl
import com.gianfranco.appfrontend.data.repository.ProgramRepositoryImpl
import com.gianfranco.appfrontend.domain.repository.AuthRepository
import com.gianfranco.appfrontend.domain.repository.ProgramRepository
import com.gianfranco.appfrontend.domain.usecase.CreateProgramUseCase
import com.gianfranco.appfrontend.domain.usecase.GetProgramsUseCase
import com.gianfranco.appfrontend.domain.usecase.LoginUseCase
import com.gianfranco.appfrontend.domain.usecase.RegisterUseCase
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {
    private val api: AppDatabaseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.BACKEND_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AppDatabaseApi::class.java)
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    private val loggingInterceptor: HttpLoggingInterceptor by lazy {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    private val authRepository: AuthRepository by lazy { AuthRepositoryImpl(api) }
    private val programRepository: ProgramRepository by lazy { ProgramRepositoryImpl(api) }

    val appUseCases: AppUseCases by lazy {
        AppUseCases(
            login = LoginUseCase(authRepository),
            register = RegisterUseCase(authRepository),
            getPrograms = GetProgramsUseCase(programRepository),
            createProgram = CreateProgramUseCase(programRepository)
        )
    }
}

data class AppUseCases(
    val login: LoginUseCase,
    val register: RegisterUseCase,
    val getPrograms: GetProgramsUseCase,
    val createProgram: CreateProgramUseCase
)
