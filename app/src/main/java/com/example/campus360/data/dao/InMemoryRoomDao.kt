package com.example.campus360.data.dao
import com.example.campus360.data.model.Room

class InMemoryRoomDao : RoomDao {

    private val rooms = mutableListOf<Room>()

    init {
        preloadRooms()
    }

    private fun preloadRooms() {
        addRoom(createRoom("H220", wheelchairAccessible = true, size = 'L', type = "Classroom"))
        addRoom(
            createRoom(
                "J1620",
                wheelchairAccessible = false,
                size = 'M',
                type = "Computer Lab"
            )
        )
        addRoom(createRoom("G323", wheelchairAccessible = true, size = 'S', type = "Office"))
    }

    private fun createRoom(
        roomCode: String,
        wheelchairAccessible: Boolean,
        size: Char,
        type: String
    ): Room {
        val building = roomCode.first()
        val floor = roomCode[1].digitToInt()

        return Room(
            name = roomCode,
            building = building,
            floor = floor,
            wheelchairAccessible = wheelchairAccessible,
            size = size,
            type = type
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

    override fun getRoomsByType(type: String): List<Room> =
        rooms.filter { it.type.equals(type, ignoreCase = true) }

}