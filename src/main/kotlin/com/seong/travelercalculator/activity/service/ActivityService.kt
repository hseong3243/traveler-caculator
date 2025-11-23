package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.Activity
import com.seong.travelercalculator.activity.domain.ActivityRepository
import com.seong.travelercalculator.activity.service.dto.CreateActivityRequest
import com.seong.travelercalculator.itinerary.domain.Itinerary
import com.seong.travelercalculator.itinerary.service.ItineraryService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ActivityService(
    val activityRepository: ActivityRepository,
    val itineraryService: ItineraryService
) {
    /**
     * 여정에 활동을 추가한다.
     */
    fun addActivityToItinerary(request: CreateActivityRequest): Activity {
        val itinerary = itineraryService.getById(request.itineraryId)
        val activity = Activity(
            name = request.name,
            itinerary = itinerary,
        )
        return activityRepository.save(activity)
    }
}
