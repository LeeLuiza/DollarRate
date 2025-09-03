package com.example.dollarrate.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dollarrate.domain.entity.CourseHistory
import com.example.dollarrate.domain.usecases.CourseHistoryUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import com.example.dollarrate.domain.entity.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val courseHistoryUseCase: CourseHistoryUseCase
) : ViewModel() {
    private val _courses = MutableStateFlow<Result<CourseHistory>>(Result.Loading)
    val courses: StateFlow<Result<CourseHistory>> = _courses

    init {
        loadCourses()
    }

    fun loadCourses() {
        viewModelScope.launch {
            val endDate = getCurrentDate(Calendar.getInstance())
            val startDate = getCurrentDate(getDaysAgo(30))
            _courses.value = Result.Loading
            _courses.value = courseHistoryUseCase.getCourseHistory(startDate, endDate)
        }
    }

    fun getDaysAgo(daysAgo: Int): Calendar {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -daysAgo)
        return calendar
    }

    fun getCurrentDate(calendar: Calendar): String {
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return dateFormat.format(calendar.time)
    }
}