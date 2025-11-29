package com.seong.travelercalculator.traveler.presentation

import com.seong.travelercalculator.common.presentation.ApiResponse
import com.seong.travelercalculator.traveler.presentation.dto.TravelerResponse
import com.seong.travelercalculator.traveler.service.TravelerService
import com.seong.travelercalculator.traveler.service.dto.CreateTravelerRequest
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class TravelerController(
    private val travelerService: TravelerService,
) {
    /**
     * 여행자를 생성한다.
     *
     * @param request 여행자 생성 요청
     */
    @PostMapping("/api/v1/travelers")
    fun createTraveler(@RequestBody request: CreateTravelerRequest): ApiResponse<TravelerResponse> {
        return ApiResponse(
            data = TravelerResponse.from(travelerService.addTravelerToTrip(request))
        )
    }
}
