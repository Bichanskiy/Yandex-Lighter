package com.example.yandexlighter.data

import com.example.yandexlighter.domain.BrightnessLevel
import com.example.yandexlighter.domain.LighterColor

fun ColorDto.toDomain(): LighterColor {
    return LighterColor(this.color)
}

fun BrightnessLevelDto.toDomain(): BrightnessLevel{
    return BrightnessLevel(this.max, this.min)
}