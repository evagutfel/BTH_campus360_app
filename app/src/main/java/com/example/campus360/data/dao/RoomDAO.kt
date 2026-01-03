package com.example.campus360.data.dao

import com.example.campus360.data.model.Room

interface RoomDao {

    fun getAllRooms(): List<Room>

    fun getRoomByName(name: String): Room?

    fun addRoom(room: Room)

    fun getRoomsInBuilding(building: Char): List<Room>

    fun getWheelchairAccessibleRooms(): List<Room>

    fun getRoomsByType(type: String): List<Room>
}
