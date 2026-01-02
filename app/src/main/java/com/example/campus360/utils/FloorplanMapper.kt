package com.example.campus360.utils

import com.example.campus360.data.model.Room

data class FloorplanKey(
    val building: Char,
    val floor: Int
)

fun floorplanKeyFromRoom(room: Room): FloorplanKey? {
    val name = room.name
    if (name.length < 2) return null

    val building = name.first()
    val floor = name[1].digitToIntOrNull() ?: return null

    return FloorplanKey(building, floor)
}
