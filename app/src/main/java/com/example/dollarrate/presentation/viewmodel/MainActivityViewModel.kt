package com.example.dollarrate.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dollarrate.domain.entity.ValCurs
import com.example.dollarrate.domain.usecases.CourseHistoryUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import com.example.dollarrate.domain.entity.ResultRate
import com.example.dollarrate.domain.util.DateUtils
import com.example.dollarrate.presentation.Prefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val courseHistoryUseCase: CourseHistoryUseCase,
    private val prefs: Prefs
) : ViewModel() {
    private val _courses = MutableStateFlow<ResultRate<ValCurs>>(ResultRate.Loading)
    val courses: StateFlow<ResultRate<ValCurs>> = _courses

    init {
        loadCourses()
    }

    fun loadCourses() {
        viewModelScope.launch {
            val endDate = DateUtils.getCurrentDate()
            val startDate = DateUtils.getDaysAgo(30)
            _courses.value = ResultRate.Loading
            _courses.value = courseHistoryUseCase.getCourseHistory(startDate, endDate)
        }
    }

    fun saveThreshold(value: String) {
        prefs.saveThreshold(value)
    }
}