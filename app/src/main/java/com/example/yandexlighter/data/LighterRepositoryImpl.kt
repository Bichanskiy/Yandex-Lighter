package com.example.yandexlighter.data

import com.example.yandexlighter.domain.BrightnessLevel
import com.example.yandexlighter.domain.LighterColor
import com.example.yandexlighter.domain.LighterRepository
import jakarta.inject.Inject

class LighterRepositoryImpl @Inject constructor(
    private val service: LighterApiService
) : LighterRepository {

    override suspend fun onLight(): Result<Unit>{
        return Result.success(service.onLight())
    }

    override suspend fun getBrightnessLevel(): Result<BrightnessLevel> {
        val result = service.getBrightnessLevel().toDomain()
        return Result.success(result)
    }

    override suspend fun getColors(): Result<List<LighterColor>> {
        val result = service.getColors().map {
            colorDto -> colorDto.toDomain()
        }
        return Result.success(result)
    }

    override suspend fun getCurrentBrightnessLevel(): Result<Int> {
        return Result.success(service.getCurrentBrightnessLevel())
    }

    override suspend fun getCurrentColor(): Result<LighterColor> {
        return Result.success(service.getCurrentColor().toDomain())
    }

    override suspend fun getState(): Result<Boolean> {
        return Result.success(service.getState())
    }

    override suspend fun offLight(): Result<Unit> {
        return Result.success(service.offLight())
    }

    override suspend fun setBrightnessLevel(level: Int): Result<Unit> {
        return Result.success(service.setBrightnessLevel(level))
    }

    override suspend fun setColor(color: String): Result<Unit> {
        return Result.success(service.setColor(color))
    }
}