package com.example.dollarrate.data.remote.dto

import org.simpleframework.xml.Attribute
import org.simpleframework.xml.ElementList
import org.simpleframework.xml.Root

@Root(name = "ValCurs", strict = false)
data class QuotesDto @JvmOverloads constructor(
    @field:Attribute(name = "Date")
    var date: String= "",

    @field:Attribute(name = "name")
    var name: String= "",

    @field:ElementList(inline = true, name = "Valute")
    var valute: List<ValuteDto> = mutableListOf<ValuteDto>()
)
