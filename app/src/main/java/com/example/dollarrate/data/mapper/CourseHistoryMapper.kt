package com.example.dollarrate.data.mapper

import com.example.dollarrate.data.remote.dto.ValCurs
import com.example.dollarrate.domain.entity.CourseHistory
import com.example.dollarrate.domain.entity.CourseRecord

class CourseHistoryMapper {
    fun toDomain(valCourse: ValCurs) = CourseHistory (
        id = valCourse.id,
        startDate = valCourse.dateRange1,
        endDate = valCourse.dateRange2,
        name = valCourse.name,
        record = valCourse.records.toList().map { record ->
            CourseRecord(
                date = record.date,
                id = record.id,
                nominal = record.nominal,
                value = record.value,
                vunitRate = ""
            )
        }
    )
}