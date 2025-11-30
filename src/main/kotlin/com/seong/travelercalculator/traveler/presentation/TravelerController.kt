package com.seong.travelercalculator.traveler.presentation

import com.seong.travelercalculator.common.presentation.ApiResponse
import com.seong.travelercalculator.traveler.presentation.dto.SearchTravelerRequest
import com.seong.travelercalculator.traveler.presentation.dto.TravelerResponse
import com.seong.travelercalculator.traveler.presentation.dto.UpdateTravelerRequest
import com.seong.travelercalculator.traveler.service.TravelerCommandService
import com.seong.travelercalculator.traveler.service.TravelerQueryService
import com.seong.travelercalculator.traveler.service.dto.CreateTravelerRequest
import com.seong.travelercalculator.traveler.service.dto.UpdateTravelerCommand
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class TravelerController(
    private val travelerQueryService: TravelerQueryService,
    private val travelerCommandService: TravelerCommandService,
) {
    /**
     * 여행자를 생성한다.
     *
     * @param request 여행자 생성 요청
     */
    @PostMapping("/api/v1/travelers")
    fun createTraveler(@RequestBody request: CreateTravelerRequest): ApiResponse<TravelerResponse> {
        return ApiResponse(
            data = TravelerResponse.from(travelerCommandService.addTravelerToTrip(request))
        )
    }

    /**
     * 여행자 목록을 조회한다.
     */
    @GetMapping("/api/v1/travelers")
    fun searchTravelers(request: SearchTravelerRequest): ApiResponse<List<TravelerResponse>> {
        return ApiResponse(
            data = travelerQueryService.findAllByTipIdWithCalculated(request.tripId)
                .map { TravelerResponse.from(it) }
        )
    }

    /**
     * 여행자를 수정한다.
     */
    @PatchMapping("/api/v1/travelers/{id}")
    fun updateTraveler(
        @PathVariable("id") travelerId: String,
        @RequestBody request: UpdateTravelerRequest
    ) {
        travelerCommandService.updateTraveler(
            UpdateTravelerCommand(
                travelerId = travelerId,
                budget = request.budget,
            )
        )
    }
}
