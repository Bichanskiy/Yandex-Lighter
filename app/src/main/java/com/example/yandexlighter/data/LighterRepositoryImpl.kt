package com.example.yandexlighter.data

import com.example.yandexlighter.domain.BrightnessLevel
import com.example.yandexlighter.domain.LighterColor
import com.example.yandexlighter.domain.LighterRepository
import jakarta.inject.Inject

class LighterRepositoryImpl @Inject constructor(
    private val service: LighterApiService
) : LighterRepository {

    override suspend fun onLight(){
        TODO("Not yet implemented")
    }

    override suspend fun getBrightnessLevel(): Result<BrightnessLevel> {
        TODO("Not yet implemented")
    }

    override suspend fun getColors(): Result<List<LighterColor>> {
        TODO("Not yet implemented")
    }

    override suspend fun getCurrentBrightnessLevel(): Result<Int> {
        TODO("Not yet implemented")
    }

    override suspend fun getCurrentColor(): Result<LighterColor> {
        TODO("Not yet implemented")
    }

    override suspend fun getState(): Result<Boolean> {
        TODO("Not yet implemented")
    }

    override suspend fun offLight() {
        TODO("Not yet implemented")
    }

    override suspend fun setBrightnessLevel(level: Int) {
        TODO("Not yet implemented")
    }

    override suspend fun setColor(color: String) {
        TODO("Not yet implemented")
    }
}