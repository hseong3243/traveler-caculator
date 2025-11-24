package com.seong.travelercalculator.traveler.service

import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.domain.TravelerRepository
import com.seong.travelercalculator.traveler.service.dto.CreateTravelerRequest
import com.seong.travelercalculator.trip.service.TripService
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class TravelerService(
    private val travelerRepository: TravelerRepository,
    private val tripService: TripService,
) {
    /**
     * 여행에 여행자를 추가한다.
     */
    fun addTravelerToTrip(request: CreateTravelerRequest): Traveler {
        val trip = tripService.getById(request.tripId)
        val traveler = Traveler(
            name = request.name,
            trip = trip,
        )
        return travelerRepository.save(traveler)
    }

    fun findAllByTripId(tripId: String) = travelerRepository.findAllByTripId(tripId)
}
