package com.example.s8076141_assessment2.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import com.example.s8076141_assessment2.api.ApiService
import javax.inject.Singleton
import retrofit2.converter.scalars.ScalarsConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "https://nit3213api.onrender.com"


    // provideRetrofit creates and configures a Retrofit instance.
    // This is a HTTP client used to make API requests.
    // @Singleton ensures only one Retrofit instance is created and reused
    // @Provides tells Hilt this function provides a dependency
    // ScalarsConverterFactory is used to handle plain String responses

    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}