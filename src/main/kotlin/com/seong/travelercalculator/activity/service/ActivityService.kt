package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.Activity
import com.seong.travelercalculator.activity.domain.ActivityRepository
import com.seong.travelercalculator.activity.domain.Expense
import com.seong.travelercalculator.activity.service.dto.CreateActivityRequest
import com.seong.travelercalculator.activity.service.dto.SearchActivityRequest
import com.seong.travelercalculator.activity.service.dto.UpdateActivityCommand
import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.service.TravelerService
import com.seong.travelercalculator.trip.service.TripService
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ActivityService(
    private val activityRepository: ActivityRepository,
    private val travelerService: TravelerService,
    private val tripService: TripService,
) {
    /**
     * 여행에 활동을 추가한다.
     * 입력으로 들어온 amount 가 0보다 큰 경우 여행자에게 균등하게 분배한다.
     */
    fun addActivityToItinerary(request: CreateActivityRequest): Activity {
        val trip = tripService.getById(request.tripId)
        val travelers = travelerService.findAllByTripId(request.tripId)

        val activity = Activity(
            name = request.name,
            trip = trip,
            activityDate = request.activityDate,
            amount = request.amount,
            expenses = distributeAmount(request.amount, travelers),
        )
        return activityRepository.save(activity)
    }

    fun distributeAmount(amount: Int, travelers: List<Traveler>): List<Expense> {
        val baseAmount = amount / travelers.size
        val remainder = amount % travelers.size

        return travelers
            .shuffled()
            .mapIndexed { idx, traveler ->
                Expense(
                    amount = if (idx < remainder) baseAmount + 1 else baseAmount,
                    traveler = traveler,
                )
            }
    }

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

    /**
     * 활동을 수정한다.
     */
    fun updateActivity(request: UpdateActivityCommand) {
        val activity = getActivityById(request.activityId)

        request.expenses.forEach {
            activity.changeExpenseAmount(it.expenseId, it.amount)
        }
    }
}
