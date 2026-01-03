package com.example.campus360.data.map_logic

import com.example.campus360.data.dao.InMemoryRoomDao
import com.example.campus360.data.map_logic.LocationDao
import com.example.campus360.data.model.Location
import com.example.campus360.data.model.Room


class CampusMapping(
    private val roomDAO: InMemoryRoomDao,
    private val locationDAO: LocationDao
)
{
    fun getRoomWLocation(roomName: String): Pair<Room, Location>?{
        val room=  roomDAO.getRoomByName(roomName)?: return null
        val location = locationDAO.getAllLocations().firstOrNull {it.ID == room.locationId}?:return null
        return room to location
    }
    fun findPathBetweenRooms(
        startRoomName: String,
        endRoomName: String
    ): List<Location> {
        val start=roomDAO.getRoomByName(startRoomName)?:return emptyList()
        val end = roomDAO.getRoomByName(endRoomName)?:return emptyList()

        val startLoc =locationDAO.getAllLocations().firstOrNull{it.ID==start.locationId}?:return emptyList()
        val endLoc =locationDAO.getAllLocations().firstOrNull{it.ID==end.locationId}?:return emptyList()

        return locationDAO.pathFinding(
            startLoc.Name,
            endLoc.Name
        )
    }
}