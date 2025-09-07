package com.example.dollarrate.data.repository

import com.example.dollarrate.data.mapper.QuotesMapper
import com.example.dollarrate.data.mapper.ValCursMapper
import com.example.dollarrate.data.remote.api.CourseService
import com.example.dollarrate.domain.entity.ValCurs
import com.example.dollarrate.domain.entity.Quotes
import com.example.dollarrate.domain.entity.ResultRate
import com.example.dollarrate.domain.repository.CourseRepository
import javax.inject.Inject

class CourseRepositoryImpl @Inject constructor(
    private val courseService: CourseService,
    private val valCursMapper: ValCursMapper,
    private val quotesMapper: QuotesMapper
) : CourseRepository {
    override suspend fun getCourseHistory(startDate: String, endDate: String): ResultRate<ValCurs> {
        return try {
            val response = courseService.getCurrencyRates(startDate, endDate)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null){
                    ResultRate.Success(valCursMapper.toDomain(body))
                }
                else
                    ResultRate.Error("Response body is null")
            } else
                ResultRate.Error("Couldn't display the course, please try again: ${response.code()}")

        } catch (e: Exception) {
            ResultRate.Error("Network error: ${e.message}")
        }
    }

    override suspend fun getQuotes(date: String): ResultRate<Quotes> {
        return try{
            val response = courseService.getCourseToday(date)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    ResultRate.Success(quotesMapper.toDomain(body))
                }
                else
                    ResultRate.Error("Response body is null")
            }
            else
                ResultRate.Error("Couldn't display the course, please try again: ${response.code()}")

        } catch (e: Exception) {
            ResultRate.Error("Network error: ${e.message}")
        }

    }
}