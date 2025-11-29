package com.seong.travelercalculator.traveler.service.dto

/**
 * 여행자 수정 요청 dto
 *
 * @param travelerId 여행자 식별자
 * @param budget 변경할 예산
 */
data class UpdateTravelerRequest(
    val travelerId: String,
    val budget: Int,
)
