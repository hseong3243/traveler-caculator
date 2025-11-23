package com.seong.travelercalculator.trip.service

import com.seong.travelercalculator.trip.domain.Trip
import com.seong.travelercalculator.trip.domain.TripRepository
import com.seong.travelercalculator.trip.service.dto.CreateTripRequest
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class TripService(
    val tripRepository: TripRepository,
) {
    /**
     * 여행을 생성한다.
     */
    fun create(request: CreateTripRequest): Trip {
        val trip = Trip(
            name = request.name,
            password = request.password,
            startDate = request.startDate,
            endDate = request.endDate,
        )
        return tripRepository.save(trip)
    }
}
