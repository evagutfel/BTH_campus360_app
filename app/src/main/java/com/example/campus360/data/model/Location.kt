package com.example.campus360.data.model

data class Location(
    val ID: Int,
    val Name: String,
    val x: Int,
    val y: Int,
    val floor: Int,
    val neighbours: MutableList<Int> = mutableListOf()
)