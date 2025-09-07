package com.example.dollarrate.data.mapper

import com.example.dollarrate.data.remote.dto.ValCursDto
import com.example.dollarrate.domain.entity.ValCurs
import com.example.dollarrate.domain.entity.Record

class ValCursMapper {
    fun toDomain(valCourse: ValCursDto) = ValCurs (
        id = valCourse.id,
        startDate = valCourse.dateRange1,
        endDate = valCourse.dateRange2,
        name = valCourse.name,
        record = valCourse.records.toList().map { record ->
            Record(
                date = record.date,
                id = record.id,
                nominal = record.nominal,
                value = record.value
            )
        }
    )
}