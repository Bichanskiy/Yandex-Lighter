package com.example.yandexlighter

import com.example.yandexlighter.data.LighterApiService
import kotlinx.coroutines.runBlocking
import org.junit.Test

import org.junit.Assert.*
import retrofit2.Retrofit

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class ExampleUnitTest {
    @Test
    fun test() {
        runBlocking {
            println("Start test")
            val json = Json { ignoreUnknownKeys = true }
            val retrofit = Retrofit.Builder()
                .baseUrl("http://195.133.53.179:1337/")
                .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
                .build()
            val service = retrofit.create(LighterApiService::class.java)
            val result = service.getCurrentBrightnessLevel()
            println(result)
        }
    }
}