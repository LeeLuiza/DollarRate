package com.example.dollarrate.data.remote.dto

import org.simpleframework.xml.Attribute
import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "Valute", strict = false)
data class ValuteDto @JvmOverloads constructor(
    @field:Attribute(name = "ID")
    var id: String = "",

    @field:Element(name = "NumCode")
    var numCode: String = "",

    @field:Element(name = "CharCode")
    var charCode: String = "",

    @field:Element(name = "Nominal")
    var nominal: Int = 0,

    @field:Element(name = "Name")
    var name: String= "",

    @field:Element(name = "Value")
    var value: String= "",

    @field:Element(name = "VunitRate")
    var vunitRate: String= ""
)
