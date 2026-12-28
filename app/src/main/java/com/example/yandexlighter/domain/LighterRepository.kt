package com.example.yandexlighter.domain

interface LighterRepository {
    suspend fun onLight()

    suspend fun offLight()

    suspend fun getState(): Result<Boolean>

    suspend fun setColor(color: String)

    suspend fun getCurrentColor(): Result<LighterColor>

    suspend fun getColors(): Result<List<LighterColor>>

    suspend fun getBrightnessLevel(): Result<BrightnessLevel>

    suspend fun setBrightnessLevel(level: Int)

    suspend fun getCurrentBrightnessLevel(): Result<Int>
}