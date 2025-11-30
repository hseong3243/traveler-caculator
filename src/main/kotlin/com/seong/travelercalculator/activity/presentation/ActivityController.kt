package com.seong.travelercalculator.activity.presentation

import com.seong.travelercalculator.activity.presentation.dto.ActivityResponse
import com.seong.travelercalculator.activity.presentation.dto.UpdateActivityRequest
import com.seong.travelercalculator.activity.service.ActivityCommandService
import com.seong.travelercalculator.activity.service.ActivityQueryService
import com.seong.travelercalculator.activity.service.dto.CreateActivityRequest
import com.seong.travelercalculator.activity.service.dto.SearchActivityRequest
import com.seong.travelercalculator.activity.service.dto.UpdateActivityCommand
import com.seong.travelercalculator.common.presentation.ApiResponse
import org.springframework.web.bind.annotation.*

@RestController
class ActivityController(
    private val activityQueryService: ActivityQueryService,
    private val activityCommandService: ActivityCommandService,
) {
    /**
     * 활동을 생성한다.
     */
    @PostMapping("/api/v1/activities")
    fun createActivity(@RequestBody request: CreateActivityRequest): ApiResponse<ActivityResponse> {
        return ApiResponse(
            data = ActivityResponse.from(activityCommandService.addActivityToItinerary(request)),
        )
    }

    /**
     * 활동을 조회한다.
     */
    @GetMapping("/api/v1/activities/{id}")
    fun getActivity(@PathVariable("id") activityId: String): ApiResponse<ActivityResponse> {
        return ApiResponse(
            data = ActivityResponse.from(activityQueryService.getActivityById(activityId))
        )
    }

    /**
     * 활동 목록을 조회한다.
     */
    @GetMapping("/api/v1/activities")
    fun searchActivities(request: SearchActivityRequest): ApiResponse<List<ActivityResponse>> {
        return ApiResponse(
            data = activityQueryService.findAll(request).map { ActivityResponse.from(it) }
        )
    }

    /**
     * 활동을 수정한다.
     */
    @PatchMapping("/api/v1/activities/{id}")
    fun updateActivity(
        @PathVariable("id") activityId: String,
        @RequestBody request: UpdateActivityRequest
    ) {
        activityCommandService.updateActivity(
            UpdateActivityCommand(
                activityId = activityId,
                expenses = request.expenses.map {
                    UpdateActivityCommand.UpdateExpenseCommand(
                        it.expenseId,
                        it.amount
                    )
                },
            )
        )
    }

    @DeleteMapping("/api/v1/activities/{id}")
    fun deleteActivity(
        @PathVariable("id") activityId: String
    ) {
        activityCommandService.deleteActivity(activityId)
    }
}
