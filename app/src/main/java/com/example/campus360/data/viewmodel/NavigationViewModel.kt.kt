package com.example.campus360.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.campus360.data.model.Room

class NavigationViewModel : ViewModel() {

    var startRoom by mutableStateOf<Room?>(null)
        private set

    var destinationRoom by mutableStateOf<Room?>(null)
        private set

    var isWheelchairBound by mutableStateOf(false)

    fun setRooms(start: Room, destination: Room) {
        startRoom = start
        destinationRoom = destination
    }
}
