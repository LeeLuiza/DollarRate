package com.example.dollarrate.domain.entity

data class Quotes(
    var date: String,
    var name: String,
    var valute: List<Valute>
)
