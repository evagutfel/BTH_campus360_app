package com.example.campus360.data.navigation

import com.example.campus360.data.model.Room

object CampusRules {

    fun betweenBuildings(
        from: Char,
        to: Char
    ): List<DirectionStep> = when (from to to) {

        'H' to 'G' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 50),
            DirectionStep(DirectionIcon.TURN_RIGHT),
            DirectionStep(DirectionIcon.WALK, value = 80),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'G')
        )

        'G' to 'H' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 80),
            DirectionStep(DirectionIcon.TURN_LEFT),
            DirectionStep(DirectionIcon.WALK, value = 50),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'H')
        )


        'H' to 'J' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 100),
            DirectionStep(DirectionIcon.TURN_RIGHT),
            DirectionStep(DirectionIcon.WALK, value = 50),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'J')
        )

        'J' to 'H' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 50),
            DirectionStep(DirectionIcon.TURN_LEFT),
            DirectionStep(DirectionIcon.WALK, value = 100),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'H')
        )

        'G' to 'J' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 30),
            DirectionStep(DirectionIcon.TURN_LEFT),
            DirectionStep(DirectionIcon.WALK, value = 150),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'J')
        )


        'J' to 'G' -> listOf(
            DirectionStep(DirectionIcon.WALK, value = 150),
            DirectionStep(DirectionIcon.TURN_RIGHT),
            DirectionStep(DirectionIcon.WALK, value = 30),
            DirectionStep(DirectionIcon.ENTER_BUILDING, building = 'G')
        )


        else -> emptyList()
    }

    fun insideBuilding(
        room: Room,
        wheelchair: Boolean
    ): List<DirectionStep> = buildList {

        add(
            if (wheelchair)
                DirectionStep(DirectionIcon.ELEVATOR, value = room.floor)
            else
                DirectionStep(DirectionIcon.STAIRS, value = room.floor)
        )

        add(DirectionStep(DirectionIcon.CORRIDOR))
        add(DirectionStep(DirectionIcon.ARRIVAL))
    }
}
