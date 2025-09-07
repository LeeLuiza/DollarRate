package com.example.dollarrate.di

import android.content.Context
import androidx.work.WorkManager
import com.example.dollarrate.data.mapper.QuotesMapper
import com.example.dollarrate.data.mapper.ValCursMapper
import com.example.dollarrate.data.remote.api.CourseService
import com.example.dollarrate.data.remote.api.RetrofitClient
import com.example.dollarrate.data.repository.CourseRepositoryImpl
import com.example.dollarrate.domain.repository.CourseRepository
import com.example.dollarrate.domain.usecases.CourseHistoryUseCase
import com.example.dollarrate.domain.usecases.ValuteHistoryUseCase
import com.example.dollarrate.presentation.Prefs
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCourseService(): CourseService {
        return RetrofitClient.courseApi
    }

    @Provides
    @Singleton
    fun provideRepository(courseService: CourseService): CourseRepository{
        return CourseRepositoryImpl(courseService, ValCursMapper(), QuotesMapper())
    }

    @Provides
    @Singleton
    fun provideCourseHistoryUseCase(repository: CourseRepository): CourseHistoryUseCase{
        return CourseHistoryUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideValuteHistoryUseCase(repository: CourseRepository): ValuteHistoryUseCase {
        return ValuteHistoryUseCase(repository)
    }

    @Provides
    fun providePrefs(@ApplicationContext context: Context): Prefs {
        return Prefs(context)
    }
}