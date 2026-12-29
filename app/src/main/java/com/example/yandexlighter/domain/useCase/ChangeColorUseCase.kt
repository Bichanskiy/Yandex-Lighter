package com.example.yandexlighter.domain.useCase

import com.example.yandexlighter.domain.LighterColor
import com.example.yandexlighter.domain.LighterRepository
import jakarta.inject.Inject

class ChangeColorUseCase @Inject constructor(
    private val repository: LighterRepository
) {
    suspend operator fun invoke(color: String, availableColor: List<LighterColor>, isOn: Boolean): Result<Unit> {
        if (availableColor.isNullOrEmpty()){
            return Result.failure(Exception("Нет достуупных цветов"))
        }
        if (!isOn){
            return Result.failure(Exception("Сначала включите лампочку"))
        }
        var isColorExists: Boolean = false
        for (col in availableColor){
            if (col.color == color){
                isColorExists = true
                break
            }
            else {
                continue
            }
        }

        if (!isColorExists){
            return Result.failure(Exception("Такого цвета не существует"))
        }
        return repository.setColor(color)
    }
}