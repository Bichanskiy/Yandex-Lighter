package com.example.yandexlighter.domain.useCase

import com.example.yandexlighter.domain.LighterRepository
import com.example.yandexlighter.domain.LighterState
import jakarta.inject.Inject

class GetLighterStateUseCase @Inject constructor(
    private val repository: LighterRepository
) {
    suspend operator fun invoke(): Result<LighterState> = runCatching {
        return Result.success(
            LighterState(
                isOn = repository.getState().getOrThrow(),
                currentColor = repository.getCurrentColor().getOrThrow().color,
                currentBrightnessLevel = repository.getCurrentBrightnessLevel().getOrThrow()
            )
        )
    }
}