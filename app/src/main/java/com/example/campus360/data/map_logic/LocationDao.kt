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
       //need to do preloadRooms()
    }

    private fun preloadLocations() {
        val H320=Location(0,"H320", 1,12,3)
        val H321=Location(1,"H321", 7,12,3)
        val H322=Location(2,"H322", 16,12,3)
        val H323=Location(3,"H323", 21,12,3)
        val H330=Location(4,"H330", 6,70,3)
        val Toilet1=Location(5,"Toilet", 17,70,3)
        val Toilet2=Location(6,"Toilet", 23,70,3)
        val Toilet3=Location(7,"Toilet", 29,70,3)
        val DisabledToilet=Location(8,"Disabled Toilet", 17,65,3)
        val Stairs=Location(9,"Stairs", 45,12,3)
        val Lift=Location(10,"Lift", 30,70,3)

        H320.neighbours.add(H321.ID)
        H321.neighbours.addAll(listOf(H320.ID, H322.ID))
        H322.neighbours.addAll(listOf(H321.ID, H323.ID))
        H323.neighbours.add(H322.ID)
        H330.neighbours.addAll(listOf(Toilet1.ID))
        Toilet1.neighbours.addAll(listOf(H330.ID, Toilet2.ID))
        Toilet2.neighbours.addAll(listOf(Toilet1.ID, Toilet3.ID))
        Toilet3.neighbours.add(Toilet2.ID)
        DisabledToilet.neighbours.add(Toilet1.ID)
        Stairs.neighbours.addAll(listOf(H323.ID, Lift.ID))
        Lift.neighbours.add(Stairs.ID)

        addLocation(H321)
        addLocation(H322)
        addLocation(H323)
        addLocation(H330)
        addLocation(Toilet1)
        addLocation(Toilet2)
        addLocation(Toilet3)
        addLocation(DisabledToilet)
        addLocation(Stairs)
        addLocation(Lift)
        listOf(H320, H321, H322, H323, H330, Toilet1, Toilet2, Toilet3, DisabledToilet, Stairs, Lift).forEach { addLocation(it)}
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
    fun pathFinding(location: String, destination: String):List<Location>{
        val start = getLocationByName(location) ?: return emptyList()
        val end = getLocationByName(destination)?: return emptyList()

        val queue = ArrayDeque<Location>()
        val from = mutableMapOf<Int, Int?>()

        queue.add(start)
        from[start.ID]=null

        while (queue.isNotEmpty())
        {val current = queue.removeFirst()
         if (current.ID==end.ID)break

        for(neighbourID in current.neighbours){
            if(!from.containsKey(neighbourID))
            {from[neighbourID]=current.ID
            queue.add(getAllLocations().first{it.ID == neighbourID})}
        }}
        val path = mutableListOf<Location>()
        var currentID: Int? = end.ID
        while(currentID !=null){
            val loc = getAllLocations().first{it.ID == currentID}
            path.add(loc)
            currentID = from[currentID]
        }
        return path.reversed()
        }


        //valid input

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

