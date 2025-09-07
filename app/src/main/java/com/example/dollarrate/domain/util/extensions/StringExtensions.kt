package com.example.dollarrate.domain.util.extensions

fun String.toRealDouble(): Double? {
    return this.replace(",", ".").toDoubleOrNull()
}