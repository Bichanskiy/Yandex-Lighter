package com.example.yandexlighter.data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface LighterApiService {
    @POST("state/on")
    suspend fun onLight()

    @POST("state/off")
    suspend fun offLight()

    @GET("state")
    suspend fun getState(): Boolean

    @POST("color/")
    suspend fun setColor(@Body color: String)

    @GET("color/names_only")
    suspend fun getColorsName(): List<String>

    @GET("color/current")
    suspend fun getCurrentColor(): ColorDto

    @GET("color/")
    suspend fun getColors(): List<ColorDto>

    @GET("brightness/")
    suspend fun getBrightnessLevel(): BrightnessLevelDto

    @POST("brightness/")
    suspend fun setBrightnessLevel(@Body level: Int)

    @GET("brightness/current")
    suspend fun getCurrentBrightnessLevel(): Int

}

