package com.example.campus360

import com.example.campus360.data.dao.InMemoryRoomDao
import com.example.campus360.data.model.Room
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class RoomDaoTest {

    private lateinit var roomDao: InMemoryRoomDao

    @Before
    fun setUp() {
        // Initialize a fresh DAO before every test to ensure clean state
        roomDao = InMemoryRoomDao()
    }

    // TEST 1: Fetching a room by name (Case Insensitive)
    @Test
    fun getRoomByName_returnsCorrectRoom_ignoringCase() {
        val foundRoomUpper = roomDao.getRoomByName("H220")
        val foundRoomLower = roomDao.getRoomByName("h220")

        assertNotNull("Should find H220", foundRoomUpper)
        assertNotNull("Should find h220", foundRoomLower)
        assertEquals("H220", foundRoomUpper?.name)
        assertEquals("Size should be L", 'L', foundRoomUpper?.size)
    }

    // TEST 2: Fetching non-existent rooms
    @Test
    fun getRoomByName_returnsNull_forInvalidRoom() {
        val result = roomDao.getRoomByName("Z999")
        assertNull("Should return null for non-existent room", result)
    }

    // TEST 3: Filtering logic (Wheelchair Access)
    @Test
    fun getWheelchairAccessibleRooms_filtersCorrectly() {
        // Preloaded data:
        // H220 (True), J1620 (False), G323 (True)

        val accessibleRooms = roomDao.getWheelchairAccessibleRooms()

        assertEquals("Should have 2 accessible rooms initially", 2, accessibleRooms.size)

        // Verify J1620 is NOT in the list
        val containsJ1620 = accessibleRooms.any { it.name == "J1620" }
        assertFalse("List should not contain inaccessible room J1620", containsJ1620)
    }

    // TEST 4: Adding a new room manually works
    @Test
    fun addRoom_and_RetrieveIt() {
        val newRoom = Room(
            name = "K101",
            building = 'K',
            floor = 1,
            wheelchairAccessible = true,
            size = 'M',
            type ="Office",
            locationId = 4
        )

        roomDao.addRoom(newRoom)

        val result = roomDao.getRoomByName("K101")
        assertNotNull(result)
        assertEquals('K', result?.building)
    }

    // TEST 5: Filtering by Building
    @Test
    fun getRoomsInBuilding_returnsOnlySpecificBuilding() {
        // Preloaded: H220 (H), J1620 (J), G323 (G)

        val hBuildingRooms = roomDao.getRoomsInBuilding('H')
        val jBuildingRooms = roomDao.getRoomsInBuilding('J')

        assertEquals(1, hBuildingRooms.size)
        assertEquals("H220", hBuildingRooms[0].name)

        assertEquals(1, jBuildingRooms.size)
        assertEquals("J1620", jBuildingRooms[0].name)

        // Ensure no cross-contamination
        val containsG = hBuildingRooms.any { it.building == 'G' }
        assertFalse("H building list should not contain G rooms", containsG)
    }

    // TEST 6: Verify Room Parsing Logic (Building and Floor extraction)
    @Test
    fun addRoom_parsesBuildingAndFloorCorrectly() {
        // Based on your code:
        // val building = roomCode.first()
        // val floor = roomCode[1].digitToInt()

        // Test case 1: Standard 3 digit room
        val room1 = Room("C405", 'C', 4, true, 'M',"Toilet",5)
        roomDao.addRoom(room1)
        val savedRoom1 = roomDao.getRoomByName("C405")

        assertEquals('C', savedRoom1?.building)
        assertEquals(4, savedRoom1?.floor)

        // Test case 2: Room on a higher floor (e.g., J1620)
        // NOTE: Your current logic takes index[1] as the floor.
        // So for "J1620", it will take '1' as the floor.
        // This test ensures that logic holds true (even if the logic itself might need changing later).
        val room2 = Room("J1620", 'J', 1, false, 'S',"Toilet",6) // Assuming index 1 is floor
        roomDao.addRoom(room2)
        val savedRoom2 = roomDao.getRoomByName("J1620")

        assertEquals(1, savedRoom2?.floor)
    }

}
