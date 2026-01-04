package com.example.campus360.data.model

data class Room(
    val name: String,
    val building: Char,
    val floor: Int,
    val wheelchairAccessible: Boolean,
    val size: Char,
    val type: String,
    val locationId: Int
)