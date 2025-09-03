package com.example.dollarrate.di

import com.example.dollarrate.data.mapper.CourseHistoryMapper
import com.example.dollarrate.data.remote.api.CourseService
import com.example.dollarrate.data.remote.api.RetrofitClient
import com.example.dollarrate.data.repository.CourseRepositoryImpl
import com.example.dollarrate.domain.repository.CourseRepository
import com.example.dollarrate.domain.usecases.CourseHistoryUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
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
        return CourseRepositoryImpl(courseService, CourseHistoryMapper())
    }

    @Provides
    @Singleton
    fun provideCourseHistoryUseCase(repository: CourseRepository): CourseHistoryUseCase{
        return CourseHistoryUseCase(repository)
    }
}