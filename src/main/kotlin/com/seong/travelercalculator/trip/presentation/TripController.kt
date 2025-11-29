package com.seong.travelercalculator.trip.presentation

import com.seong.travelercalculator.common.presentation.ApiResponse
import com.seong.travelercalculator.trip.presentation.dto.TripResponse
import com.seong.travelercalculator.trip.service.TripService
import com.seong.travelercalculator.trip.service.dto.CreateTripRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class TripController(
    private val tripService: TripService,
) {
    /**
     * 여행을 생성한다.
     *
     * @param request 여행 생성 요청
     */
    @PostMapping("/api/v1/trips")
    fun createTrip(
        @RequestBody request: CreateTripRequest
    ): ApiResponse<TripResponse> {
        return ApiResponse(
            data = TripResponse.from(tripService.create(request))
        )
    }

    /**
     * 여행을 조회한다.
     *
     * @param tripId 여행의 식별자
     */
    @GetMapping("/api/v1/trips/{id}")
    fun getTrip(
        @PathVariable("id") tripId: String
    ): ApiResponse<TripResponse> {
        return ApiResponse(
            data = TripResponse.from(tripService.getById(tripId))
        )
    }
}
