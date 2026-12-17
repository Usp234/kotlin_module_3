package com.example.kotlinmodule3.todo.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlinmodule3.todo.presentation.ui.component.TodoRow
import com.example.kotlinmodule3.todo.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        when (state) {
            TodoUiState.Loading -> item { Text("Загрузка задач…") }
            TodoUiState.LoadFailed -> item { Text("Не удалось загрузить список задач.") }
            is TodoUiState.Ready -> {
                item {
                    Text(
                        "Выполнено ${state.items.count { it.isCompleted }} из ${state.items.size}",
                        style = MaterialTheme.typography.titleLarge,
                    )
                }
                items(state.items, key = { it.id }) { task ->
                    TodoRow(task, onOpen = { onOpen(task.id) }, onToggle = { onToggle(task.id) })
                }
            }
        }
    }
}
