package com.example.dollarrate.di

import com.example.dollarrate.domain.usecases.ValuteHistoryUseCase
import com.example.dollarrate.presentation.Prefs
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ValuteHistoryUseCaseEntryPoint {
    fun valuteHistoryUseCase(): ValuteHistoryUseCase
}

@EntryPoint
@InstallIn(SingletonComponent::class)
interface PrefsEntryPoint {
    fun prefs(): Prefs
}