package com.example.yandexlighter.domain.useCase

import com.example.yandexlighter.domain.BrightnessLevel
import com.example.yandexlighter.domain.LighterRepository
import jakarta.inject.Inject

class ChangeBrightnessUseCase @Inject constructor(
    private val repository: LighterRepository
) {
    suspend operator fun invoke(level: Int, brightnessLevel: BrightnessLevel): Result<Unit> {
        if (level < brightnessLevel.min){
            return Result.failure(Exception("Значение должно быть больше ${brightnessLevel.min}"))
        }
        else if (level > brightnessLevel.max){
            return Result.failure(Exception("Значение должно быть меньше ${brightnessLevel.max}"))
        }
        else {
            return repository.setBrightnessLevel(level)
        }
    }
}