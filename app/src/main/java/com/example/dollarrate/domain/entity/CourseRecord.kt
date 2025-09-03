package com.example.dollarrate.domain.entity

data class CourseRecord(
    val date: String,
    val id: String,
    val nominal: Int,
    val value: String,
    val vunitRate: String
)
