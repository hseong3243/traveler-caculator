package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.Activity
import com.seong.travelercalculator.activity.domain.ActivityRepository
import com.seong.travelercalculator.activity.service.dto.SearchActivityRequest
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class ActivityQueryService(
    private val activityRepository: ActivityRepository
) {
    fun getActivityById(activityId: String): Activity {
        return activityRepository.findByIdOrNull(activityId)
            ?: throw NoSuchElementException("존재하지 않는 활동입니다.")
    }

    fun findAll(request: SearchActivityRequest): List<Activity> {
        request.activityDate?.let {
            return activityRepository.findAllByTripIdAndActivityDate(request.tripId, request.activityDate)
        }
        return activityRepository.findAllByTripId(request.tripId)
    }
}
