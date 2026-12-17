package com.example.kotlinmodule3.todo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinmodule3.todo.domain.model.TodoItem
import com.example.kotlinmodule3.todo.domain.usecase.GetTodosUseCase
import com.example.kotlinmodule3.todo.domain.usecase.ToggleTodoUseCase
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONException

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data object LoadFailed : TodoUiState
    data class Ready(val items: List<TodoItem>) : TodoUiState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase,
) : ViewModel() {
    private val mutableState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val state = mutableState.asStateFlow()

    init {
        viewModelScope.launch {
            mutableState.value = try {
                TodoUiState.Ready(getTodos())
            } catch (_: IOException) {
                TodoUiState.LoadFailed
            } catch (_: JSONException) {
                TodoUiState.LoadFailed
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            mutableState.value = TodoUiState.Ready(getTodos())
        }
    }
}
