package com.example.yandexlighter.data

import kotlinx.serialization.Serializable

@Serializable
data class BrightnessLevelDto(
    val max: Int,
    val min: Int,
    val precision: Int
)