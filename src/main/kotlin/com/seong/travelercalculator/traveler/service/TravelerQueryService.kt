package com.seong.travelercalculator.traveler.service

import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.domain.TravelerRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class TravelerQueryService(
    private val travelerRepository: TravelerRepository
) {
    /**
     * 여행에 해당하는 여행자 목록을 조회한다.
     */
    fun findAllByTripId(tripId: String): List<Traveler> {
        val travelers = travelerRepository.findAllByTripId(tripId)

        return travelers
    }

    fun getById(travelerId: String): Traveler {
        val traveler = travelerRepository.findByIdOrNull(travelerId)
            ?: throw NoSuchElementException("존재하지 않는 여행자입니다.")
        return traveler
    }
}
