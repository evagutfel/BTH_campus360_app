package com.example.campus360

import com.example.campus360.data.model.Room
import com.example.campus360.data.viewmodel.NavigationViewModel
import org.junit.Assert.*
import org.junit.Test

class NavigationViewModelTest {

    @Test
    fun `initial state is empty`() {
        val viewModel = NavigationViewModel()

        assertNull("Start room should be null initially", viewModel.startRoom)
        assertNull("Destination room should be null initially", viewModel.destinationRoom)
        assertFalse("Wheelchair bound should default to false", viewModel.isWheelchairBound)
    }

    @Test
    fun `setRooms updates the state correctly`() {
        val viewModel = NavigationViewModel()

        val roomA = Room("A101", 'A', 1, true, 'S',"Toilet",1)
        val roomB = Room("B202", 'B', 2, false, 'L',"Office",2)

        viewModel.setRooms(roomA, roomB)

        assertEquals(roomA, viewModel.startRoom)
        assertEquals(roomB, viewModel.destinationRoom)
    }

    @Test
    fun `can toggle wheelchair state`() {
        val viewModel = NavigationViewModel()

        // Simulate user toggling the switch
        viewModel.isWheelchairBound = true

        assertTrue(viewModel.isWheelchairBound)
    }
}
