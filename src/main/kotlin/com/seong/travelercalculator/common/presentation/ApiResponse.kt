package com.seong.travelercalculator.common.presentation

/**
 * 공통으로 사용할 api 응답
 */
data class ApiResponse<T>(
    val data: T
)
