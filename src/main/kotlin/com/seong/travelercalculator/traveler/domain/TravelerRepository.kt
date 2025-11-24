package com.seong.travelercalculator.traveler.domain

import org.springframework.data.jpa.repository.JpaRepository

interface TravelerRepository : JpaRepository<Traveler, String> {
    fun findAllByTripId(tripId: String): List<Traveler>
}
