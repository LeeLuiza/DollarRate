package com.example.dollarrate.domain.usecases

import com.example.dollarrate.domain.repository.CourseRepository
import javax.inject.Inject

class ValuteHistoryUseCase @Inject constructor(
    private val repository: CourseRepository
) {
    suspend fun getQuotes(date: String) =
        repository.getQuotes(date)
}