package com.example.yandexlighter.data

import kotlinx.serialization.Serializable

@Serializable
data class ColorDto(
    val id: Int,
    val name: String,
    val type: String,
    val color: String
)