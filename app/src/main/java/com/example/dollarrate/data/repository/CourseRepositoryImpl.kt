package com.example.dollarrate.data.repository

import com.example.dollarrate.data.mapper.CourseHistoryMapper
import com.example.dollarrate.data.remote.api.CourseService
import com.example.dollarrate.domain.entity.CourseHistory
import com.example.dollarrate.domain.entity.Result
import com.example.dollarrate.domain.repository.CourseRepository
import javax.inject.Inject

class CourseRepositoryImpl @Inject constructor(
    private val courseService: CourseService,
    private val mapper: CourseHistoryMapper
) : CourseRepository {
    override suspend fun getCourseHistory(startDate: String, endDate: String): Result<CourseHistory> {

        return try {
            val response = courseService.getCurrencyRates(startDate, endDate)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null){
                    Result.Success(mapper.toDomain(body))
                }
                else
                    Result.Error("Response body is null")
            } else {
                Result.Error("Couldn't display the course, please try again: ${response.code()}")
            }
        } catch (e: Exception) {
            Result.Error("Network error: ${e.message}")
        }
    }
}