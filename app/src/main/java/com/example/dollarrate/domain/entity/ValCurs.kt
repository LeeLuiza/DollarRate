package com.example.dollarrate.domain.entity

data class ValCurs (
    val id: String,
    val startDate: String,
    val endDate: String,
    val name: String,
    val record: List<Record>
)