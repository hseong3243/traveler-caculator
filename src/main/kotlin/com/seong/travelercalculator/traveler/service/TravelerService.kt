package com.seong.travelercalculator.traveler.service

import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.domain.TravelerRepository
import com.seong.travelercalculator.traveler.service.dto.CreateTravelerRequest
import com.seong.travelercalculator.traveler.service.dto.UpdateTravelerCommand
import com.seong.travelercalculator.trip.service.TripService
import jakarta.transaction.Transactional
import org.springframework.data.repository.findByIdOrNull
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

    /**
     * 여행에 해당하는 여행자 목록을 조회한다.
     */
    fun findAllByTripId(tripId: String) = travelerRepository.findAllByTripId(tripId)

    /**
     * 여행자를 수정한다.
     */
    fun updateTraveler(request: UpdateTravelerCommand) {
        val traveler = getById(request)

        traveler.changeBudget(request.budget)
    }

    private fun getById(request: UpdateTravelerCommand): Traveler {
        val traveler = travelerRepository.findByIdOrNull(request.travelerId)
            ?: throw NoSuchElementException("존재하지 않는 여행자입니다.")
        return traveler
    }
}
