package com.example.campus360.data.navigation

import com.example.campus360.data.model.Room

object PathInstructionBuilder {

    fun build(
        start: Room,
        destination: Room,
        wheelchair: Boolean
    ): List<DirectionStep> {

        val steps = mutableListOf<DirectionStep>()

        if (start.building != destination.building) {
            steps += CampusRules.betweenBuildings(
                start.building,
                destination.building
            )
        }

        steps += CampusRules.insideBuilding(destination, wheelchair)

        return steps
    }
}
