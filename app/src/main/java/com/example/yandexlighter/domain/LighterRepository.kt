package com.example.yandexlighter.domain

interface LighterRepository {
    suspend fun onLight(): Result<Unit>

    suspend fun offLight(): Result<Unit>

    suspend fun getState(): Result<Boolean>

    suspend fun setColor(color: String): Result<Unit>

    suspend fun getCurrentColor(): Result<LighterColor>

    suspend fun getColors(): Result<List<LighterColor>>

    suspend fun getBrightnessLevel(): Result<BrightnessLevel>

    suspend fun setBrightnessLevel(level: Int): Result<Unit>

    suspend fun getCurrentBrightnessLevel(): Result<Int>
}