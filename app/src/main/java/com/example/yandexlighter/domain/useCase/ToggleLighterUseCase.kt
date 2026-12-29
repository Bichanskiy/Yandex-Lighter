package com.example.yandexlighter.domain.useCase

import com.example.yandexlighter.domain.LighterRepository
import jakarta.inject.Inject

class ToggleLighterUseCase @Inject constructor(
    private val repository: LighterRepository
) {
    suspend operator fun invoke(isOn: Boolean): Result<Unit> {
        if (isOn){
            return repository.onLight()
        }
        else {
            return repository.offLight()
        }
    }
}