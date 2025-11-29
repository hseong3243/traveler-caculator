package com.seong.travelercalculator.traveler.presentation.dto

import com.seong.travelercalculator.traveler.domain.Traveler

/**
 * 여행자 응답 dto
 *
 * @property id 식별자
 * @property name 여행자 이름
 * @property budget 예산
 */
data class TravelerResponse(
    val id: String,
    val name: String,
    val budget: Int,
) {
    companion object {
        fun from(traveler: Traveler): TravelerResponse {
            return TravelerResponse(
                id = traveler.id,
                name = traveler.name,
                budget = traveler.budget,
            )
        }
    }
}
