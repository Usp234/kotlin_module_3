package com.example.kotlinmodule3.todo.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlinmodule3.todo.presentation.viewmodel.TodoUiState

@Composable
fun TodoDetailScreen(
    id: Int,
    state: TodoUiState,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        when (state) {
            TodoUiState.Loading -> Text("Загрузка задачи…")
            TodoUiState.LoadFailed -> Text("Не удалось загрузить задачу.")
            is TodoUiState.Ready -> {
                val task = state.items.firstOrNull { it.id == id }
                if (task == null) {
                    Text("Задача не найдена.")
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(task.title, style = MaterialTheme.typography.headlineSmall)
                            Text(task.description, style = MaterialTheme.typography.bodyLarge)
                            Text(
                                if (task.isCompleted) "Статус: выполнено" else "Статус: в работе",
                                style = MaterialTheme.typography.titleMedium,
                            )
                        }
                    }
                }
            }
        }
        Button(onClick = onBack) { Text("Назад") }
    }
}
