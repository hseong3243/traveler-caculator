package com.seong.travelercalculator.traveler.service

import com.seong.travelercalculator.activity.service.ExpenseQueryService
import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.domain.TravelerRepository
import com.seong.travelercalculator.traveler.service.dto.TravelerResult
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class TravelerQueryService(
    private val travelerRepository: TravelerRepository,
    private val expenseQueryService: ExpenseQueryService,
) {
    /**
     * 여행에 해당하는 여행자 목록을 조회한다.
     */
    fun findAllByTripId(tripId: String): List<Traveler> {
        val travelers = travelerRepository.findAllByTripId(tripId)
        return travelers
    }

    /**
     * 여행에 해당하는 여행자 목록을 조회한다.
     * 지금까지의 지출의 합을 제한 예산이 얼마인지도 계산한다.
     */
    fun findAllByTipIdWithCalculated(tripId: String): List<TravelerResult> {
        val travelers = findAllByTripId(tripId)

        val sumOfExpenses = expenseQueryService.findAllByTravelerIds(travelers.map { it.id })
            .groupBy { it.traveler.id }
            .mapValues { (_, expenses) ->
                expenses.sumOf { it.amount }
            }

        return travelers.map {
            val sumOfExpense = sumOfExpenses[it.id] ?: 0

            TravelerResult(
                id = it.id,
                name = it.name,
                budget = it.budget,
                remainingBudget = it.budget - sumOfExpense,
            )
        }
    }

    fun getById(travelerId: String): Traveler {
        val traveler = travelerRepository.findByIdOrNull(travelerId)
            ?: throw NoSuchElementException("존재하지 않는 여행자입니다.")
        return traveler
    }
}
