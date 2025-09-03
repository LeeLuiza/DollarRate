package com.example.dollarrate.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dollarrate.domain.entity.CourseHistory
import com.example.dollarrate.domain.entity.CourseRecord
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dollarrate.domain.entity.Result
import com.example.dollarrate.presentation.viewmodel.MainActivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseScreen(
    viewModel: MainActivityViewModel = hiltViewModel()
) {
    val courseState by viewModel.courses.collectAsState()

    Scaffold (
        topBar = {
            TopAppBar (
                title = { Text("List of courses") }
            )
        }
    ){ innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when(val state = courseState) {
                is Result.Loading -> {
                    LoadingIndicator()
                }
                is Result.Success -> {
                    CourseList(state.data)
                }
                is Result.Error -> {
                    ErrorMessage(
                        message = state.message,
                        onRetry = { viewModel.loadCourses() }
                    )
                }
            }
        }
    }
}

@Composable
fun CourseList(courseHistory: CourseHistory) {
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(courseHistory.record) { record ->
            CourseItem(record)
        }

    }
}

@Composable
fun CourseItem(record: CourseRecord) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column (
            modifier = Modifier
                .wrapContentHeight()
                .padding(8.dp)
        ) {
            Text(
                text = "Date: ${record.date}"
            )
            Text (
                text = "Course: ${record.value}"
            )
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorMessage(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onRetry) {
            Text("Repeat")
        }
    }
}