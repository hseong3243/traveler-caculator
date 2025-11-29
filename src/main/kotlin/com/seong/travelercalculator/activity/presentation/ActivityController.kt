package com.seong.travelercalculator.activity.presentation

import com.seong.travelercalculator.activity.presentation.dto.ActivityResponse
import com.seong.travelercalculator.activity.service.ActivityService
import com.seong.travelercalculator.activity.service.dto.CreateActivityRequest
import com.seong.travelercalculator.common.presentation.ApiResponse
import org.springframework.web.bind.annotation.*

@RestController
class ActivityController(
    private val activityService: ActivityService,
) {
    /**
     * 활동을 생성한다.
     */
    @PostMapping("/api/v1/activities")
    fun createActivity(@RequestBody request: CreateActivityRequest): ApiResponse<ActivityResponse> {
        return ApiResponse(
            data = ActivityResponse.from(activityService.addActivityToItinerary(request)),
        )
    }

    /**
     * 활동을 조회한다.
     */
    @GetMapping("/api/v1/activities/{id}")
    fun getActivity(@PathVariable("id") activityId: String): ApiResponse<ActivityResponse> {
        return ApiResponse(
            data = ActivityResponse.from(activityService.getActivityById(activityId))
        )
    }
}
