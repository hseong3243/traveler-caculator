package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.ExpenseRepository
import com.seong.travelercalculator.activity.service.dto.UpdateExpenseRequest
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ExpenseService(
    private val expenseRepository: ExpenseRepository,
) {
    /**
     * 지출을 수정한다.
     *
     * @param request 지출 수정 요청
     */
    fun updateExpense(request: UpdateExpenseRequest) {
        val expense = expenseRepository.findByTravelerId(request.travelerId)
            ?: throw NoSuchElementException("존재하지 않는 여행자입니다.")

        expense.changeAmount(request.amount)
    }
}
