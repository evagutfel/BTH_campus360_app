package com.example.campus360.data.navigation

data class DirectionStep(
    val icon: DirectionIcon,
    val value: Int? = null,      // meters / floors
    val building: Char? = null
)
