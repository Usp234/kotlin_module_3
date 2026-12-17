package com.example.kotlinmodule3.practice06

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlinmodule3.practice01.practiceCardItems
import com.example.kotlinmodule3.practice04.CounterPanel

@Composable
fun AdaptiveHomeScreen(
    widthClass: WindowWidthSizeClass,
    count: Int,
    onIncrement: () -> Unit,
    onDetails: () -> Unit,
    onTodo: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (widthClass) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(modifier = modifier.fillMaxSize()) {
                LazyColumn(
                    modifier = Modifier.weight(1.25f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    item { PracticeHeading() }
                    practiceCardItems()
                }
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 4.dp, top = 16.dp, end = 16.dp, bottom = 16.dp),
                ) {
                    item { HomeControls(count, onIncrement, onDetails, onTodo) }
                }
            }
        }
        else -> {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item { HomeControls(count, onIncrement, onDetails, onTodo) }
                item { PracticeHeading() }
                practiceCardItems()
            }
        }
    }
}

@Composable
private fun HomeControls(count: Int, onIncrement: () -> Unit, onDetails: () -> Unit, onTodo: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        CounterPanel(count, onIncrement, Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = onDetails, modifier = Modifier.weight(1f)) {
                Text("Details")
            }
            Button(onClick = onTodo, modifier = Modifier.weight(1f)) {
                Text("TodoList")
            }
        }
    }
}

@Composable
private fun PracticeHeading() {
    Text("Практические задания", style = MaterialTheme.typography.titleLarge)
}
