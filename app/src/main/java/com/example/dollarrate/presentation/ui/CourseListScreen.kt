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
import com.example.dollarrate.domain.entity.ValCurs
import com.example.dollarrate.domain.entity.Record
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dollarrate.domain.entity.ResultRate
import com.example.dollarrate.presentation.viewmodel.MainActivityViewModel
import com.example.dollarrate.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseScreen(
    viewModel: MainActivityViewModel = hiltViewModel()
) {
    val courseState by viewModel.courses.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var threshold by remember { mutableStateOf("75")  }

    Scaffold (
        topBar = {
            TopAppBar (
                title = {
                    Text(stringResource(R.string.list_courses))
                }
            )
        }
    ){ innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when(val state = courseState) {
                is ResultRate.Loading -> {
                    LoadingIndicator()
                }
                is ResultRate.Success -> {
                    CourseList(state.data)
                }
                is ResultRate.Error -> {
                    ErrorMessage(
                        message = state.message,
                        onRetry = { viewModel.loadCourses() }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Button(onClick = { showDialog = true }) {
                    Text(stringResource(R.string.set_threshold))
                }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text(stringResource(R.string.enter_number)) },
                text = {
                    TextField(
                        value = threshold,
                        onValueChange = { threshold = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val number = threshold.toIntOrNull()
                            if (number != null) {
                                threshold = number.toString()
                                viewModel.saveThreshold(number.toString())
                                showDialog = false
                            }
                        }
                    ) {
                        Text(stringResource(R.string.ok))
                    }
                }
            )
        }
    }
}

@Composable
fun CourseList(courseHistory: ValCurs) {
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
fun CourseItem(record: Record) {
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
            Text(stringResource(R.string.date) + record.date)
            Text (stringResource(R.string.course) + record.value)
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
            Text(stringResource(R.string.repeat))
        }
    }
}