package com.example.dollarrate.data.remote.api

import com.example.dollarrate.data.remote.dto.QuotesDto
import com.example.dollarrate.data.remote.dto.ValCursDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CourseService {
    @GET("scripts/XML_dynamic.asp")
    suspend fun getCurrencyRates (
        @Query("date_req1") startDate: String,
        @Query("date_req2") endDate: String,
        @Query("VAL_NM_RQ") id: String = "R01235"
    ): Response<ValCursDto>

    @GET("scripts/XML_daily.asp")
    suspend fun getCourseToday(
        @Query("date_req1") date: String
    ) : Response<QuotesDto>
}