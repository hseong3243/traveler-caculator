package com.seong.travelercalculator.trip.service

import com.seong.travelercalculator.trip.domain.Trip
import com.seong.travelercalculator.trip.domain.TripRepository
import com.seong.travelercalculator.trip.service.dto.CreateTripRequest
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class TripService(
    private val tripRepository: TripRepository,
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

    @Transactional(readOnly = true)
    fun getById(tripId: String): Trip {
        return tripRepository.findByIdOrNull(tripId) ?: throw NoSuchElementException("존재하지 않는 여행입니다.")
    }
}
