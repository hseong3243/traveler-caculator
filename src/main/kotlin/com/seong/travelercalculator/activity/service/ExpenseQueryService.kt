package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.Expense
import com.seong.travelercalculator.activity.domain.ExpenseRepository
import org.springframework.stereotype.Service

@Service
class ExpenseQueryService(
    private val expenseRepository: ExpenseRepository
) {
    fun findAllByTravelerIds(travelerIds: List<String>): List<Expense> {
        return expenseRepository.findAllByTravelerIdIn(travelerIds)
    }
}
