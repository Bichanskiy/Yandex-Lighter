package com.example.yandexlighter.di

import com.example.yandexlighter.data.LighterApiService
import com.example.yandexlighter.data.LighterRepositoryImpl
import com.example.yandexlighter.domain.LighterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Named
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Named("baseUrl")
    @Provides
    fun provideBaseUrl(): String {
        return "http://195.133.53.179:1337/"
    }

    @Provides
    @Singleton
    fun provideRetrofit(@Named("baseUrl") baseUrl: String): Retrofit{
        val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideLighterApiService(retrofit: Retrofit): LighterApiService{
        return retrofit.create(LighterApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideLighterRepository(impl: LighterRepositoryImpl): LighterRepository {
        return impl
    }
}