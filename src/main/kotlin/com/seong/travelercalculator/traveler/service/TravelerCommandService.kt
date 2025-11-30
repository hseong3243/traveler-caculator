package com.seong.travelercalculator.traveler.service

import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.domain.TravelerRepository
import com.seong.travelercalculator.traveler.service.dto.CreateTravelerRequest
import com.seong.travelercalculator.traveler.service.dto.UpdateTravelerCommand
import com.seong.travelercalculator.trip.service.TripService
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class TravelerCommandService(
    private val travelerRepository: TravelerRepository,
    private val travelerQueryService: TravelerQueryService,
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

    /**
     * 여행자를 수정한다.
     */
    fun updateTraveler(request: UpdateTravelerCommand) {
        val traveler = travelerQueryService.getById(request.travelerId)

        traveler.changeBudget(request.budget)
    }
}
