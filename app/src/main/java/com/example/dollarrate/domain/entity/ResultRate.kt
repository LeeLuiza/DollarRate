package com.example.dollarrate.domain.entity

sealed class ResultRate<out T> {
    data class Success<out T>(val data: T): ResultRate<T>()
    data class Error(val message: String, val errorCode: Int? = null): ResultRate<Nothing>()
    object Loading: ResultRate<Nothing>()
}