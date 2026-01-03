package com.example.campus360.data.dao

import com.example.campus360.data.model.Room
import com.example.campus360.data.model.Location

class InMemoryRoomDao : RoomDao {

    private val rooms = mutableListOf<Room>()

    init {
        preloadRooms()
    }

    private fun preloadRooms() {
        addRoom(createRoom("H220", wheelchairAccessible = true, size = 'L',1))
        addRoom(createRoom("J1620", wheelchairAccessible = false, size = 'M',17))
        addRoom(createRoom("G323", wheelchairAccessible = true, size = 'S',18))
    }

    private fun createRoom(
        roomCode: String,
        wheelchairAccessible: Boolean,
        size: Char,
        Loc: Int
    ): Room {
        val building = roomCode.first()
        val floor = roomCode[1].digitToInt()

        return Room(
            name = roomCode,
            building = building,
            floor = floor,
            wheelchairAccessible = wheelchairAccessible,
            size = size,
            locationId = Loc
        )
    }

    override fun getAllRooms(): List<Room> = rooms

    override fun getRoomByName(name: String): Room? =
        rooms.find { it.name.equals(name, ignoreCase = true) }

    override fun addRoom(room: Room) {
        rooms.add(room)
    }

    override fun getRoomsInBuilding(building: Char): List<Room> =
        rooms.filter { it.building == building }

    override fun getWheelchairAccessibleRooms(): List<Room> =
        rooms.filter { it.wheelchairAccessible }
}

