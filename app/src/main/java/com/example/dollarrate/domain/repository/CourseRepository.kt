package com.example.dollarrate.domain.repository

import com.example.dollarrate.domain.entity.CourseHistory
import com.example.dollarrate.domain.entity.Result

interface CourseRepository {
    suspend fun getCourseHistory(startDate: String, endDate: String): Result<CourseHistory>
}