package com.example.dollarrate.data.remote.dto

import org.simpleframework.xml.Attribute
import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "Record", strict = false)
data class RecordDto @JvmOverloads constructor(
    @field:Attribute(name = "Date")
    var date: String = "",

    @field:Attribute(name = "Id")
    var id: String = "R01235",

    @field:Element(name = "Nominal")
    var nominal: Int = 0,

    @field:Element(name = "Value")
    var value: String = ""
)