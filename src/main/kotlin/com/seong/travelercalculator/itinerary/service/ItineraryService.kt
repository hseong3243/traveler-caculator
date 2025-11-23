package com.seong.travelercalculator.itinerary.service

import com.seong.travelercalculator.itinerary.domain.Itinerary
import com.seong.travelercalculator.itinerary.domain.ItineraryRepository
import com.seong.travelercalculator.itinerary.service.dto.CreateItineraryRequest
import com.seong.travelercalculator.trip.service.TripService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ItineraryService(
    private val itineraryRepository: ItineraryRepository,
    private val tripService: TripService,
) {
    /**
     * 여행에 여정을 추가한다.
     */
    fun addItineraryToTrip(request: CreateItineraryRequest) {
        val trip = tripService.getById(request.tripId)
        Itinerary(
            name = request.name,
            itineraryDate = request.itineraryDate,
            trip = trip,
        )
    }
}
