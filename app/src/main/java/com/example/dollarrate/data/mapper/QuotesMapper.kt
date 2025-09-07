package com.example.dollarrate.data.mapper

import com.example.dollarrate.data.remote.dto.QuotesDto
import com.example.dollarrate.domain.entity.Quotes
import com.example.dollarrate.domain.entity.Valute

class QuotesMapper {
    fun toDomain(quotesDto: QuotesDto) = Quotes(
        date = quotesDto.date,
        name = quotesDto.name,
        valute = quotesDto.valute.toList().map { valute ->
            Valute(
                id = valute.id,
                name = valute.name,
                value = valute.value,
                nominal = valute.nominal,
                charCode = valute.charCode,
                numCode = valute.numCode
            )
        }
    )
}