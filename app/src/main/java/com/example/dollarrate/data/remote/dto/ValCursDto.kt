package com.example.dollarrate.data.remote.dto

import org.simpleframework.xml.Attribute
import org.simpleframework.xml.ElementList
import org.simpleframework.xml.Root

@Root(name = "ValCurs", strict = false)
data class ValCursDto @JvmOverloads constructor(
    @field:Attribute(name = "ID")
    var id: String = "R01235",

    @field:Attribute(name = "DateRange1")
    var dateRange1: String = "",

    @field:Attribute(name = "DateRange2")
    var dateRange2: String = "",

    @field:Attribute(name = "name")
    var name: String = "",

    @field:ElementList(inline = true, name = "Record")
    var records: MutableList<RecordDto> = mutableListOf()
)
