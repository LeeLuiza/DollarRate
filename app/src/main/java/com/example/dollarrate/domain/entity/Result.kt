package com.example.dollarrate.domain.entity

sealed class Result<out T> {
    data class Success<out T>(val data: T): Result<T>()
    data class Error(val message: String, val errorCode: Int? = null): Result<Nothing>()
    object Loading: Result<Nothing>()
}