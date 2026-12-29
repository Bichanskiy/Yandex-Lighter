package com.example.yandexlighter.domain

data class LighterState(
    var isOn: Boolean,
    var currentColor: String,
    var currentBrightnessLevel: Int
)