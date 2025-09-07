package com.example.dollarrate.domain.repository

import com.example.dollarrate.domain.entity.ValCurs
import com.example.dollarrate.domain.entity.Quotes
import com.example.dollarrate.domain.entity.ResultRate

interface CourseRepository {
    suspend fun getCourseHistory(startDate: String, endDate: String): ResultRate<ValCurs>
    suspend fun getQuotes(date: String): ResultRate<Quotes>
}