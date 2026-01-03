package com.example.campus360.data.map_logic

import com.example.campus360.data.map_logic.MapBackend
import com.example.campus360.data.model.Location
import com.example.campus360.data.model.Room
import com.example.campus360.data.dao.RoomDAO
//MapBackend extended?
class LocationDao {

    private val locations = mutableListOf<Location>()
    private val rooms = mutableListOf<Room>()
    init {
        preloadLocations()
        preloadRooms()
    }

    private fun preloadLocations() {
        addLocation(createLocation(0,"H320", 1,12,3))
        addLocation(createLocation(1,"H321", 7,12,3))
        addLocation(createLocation(2,"H322", 16,12,3))
        addLocation(createLocation(3,"H323", 21,12,3))
        addLocation(createLocation(4,"H330", 6,70,3))
        addLocation(createLocation(5,"Toilet", 17,70,3))
        addLocation(createLocation(6,"Toilet", 23,70,3))
        addLocation(createLocation(7,"Toilet", 29,70,3))
        addLocation(createLocation(8,"Disabled Toilet", 17,65,3))
        addLocation(createLocation(9,"Stairs", 45,12,3))
        addLocation(createLocation(10,"Lift", 30,70,3))

    }

    private fun createLocation(
        id: Int,
        locationName: String,
        x: Int,
        y: Int,
        floor: Int,

        ): Location {
        val identification = id
        val name = locationName[1].toString() //to string
        val xCoordinate = x
        val yCoordinate = y
        val Floor = floor

        return Location(
            ID = identification,
            Name = name,
            x = xCoordinate,
            y = yCoordinate,
            floor = Floor
        )
    }
    fun pathFinding(location: String, destination: String)
    {
        //valid input
        val loc = getLocationByName(location)
        val dest = getLocationByName(destination)
        while loc.x!=dest.x || loc.y!=dest.y||loc.floor!=dest.floor{
        if (loc.x ==dest.x && loc.floor == dest.floor)
        { if(loc.x > dest.x)
        {"Turn left"}
            else{"Turn Right"}
        }}
    }
//need to add override
     fun getAllLocations(): List<Location> = locations

     fun getLocationByName(nameInput: String): Location? =
        locations.find { it.Name.equals(nameInput, ignoreCase = true) }

     fun addLocation(location: Location) {
        locations.add(location)
    }

    //override fun getLocationsInFloor(floor: Int): List<Location> =
    //  locations.filter { it.floor == floor }


}

