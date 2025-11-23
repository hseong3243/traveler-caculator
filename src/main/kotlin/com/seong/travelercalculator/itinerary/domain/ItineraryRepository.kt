package com.seong.travelercalculator.itinerary.domain

import org.springframework.data.jpa.repository.JpaRepository

interface ItineraryRepository: JpaRepository<Itinerary, String>
