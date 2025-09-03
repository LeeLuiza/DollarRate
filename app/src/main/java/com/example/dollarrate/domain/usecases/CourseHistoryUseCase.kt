package com.example.dollarrate.domain.usecases

import com.example.dollarrate.domain.repository.CourseRepository
import javax.inject.Inject

class CourseHistoryUseCase @Inject constructor(
    private val repository: CourseRepository
) {
    suspend fun getCourseHistory(startDate: String, endDate: String) =
        repository.getCourseHistory(startDate, endDate)
}