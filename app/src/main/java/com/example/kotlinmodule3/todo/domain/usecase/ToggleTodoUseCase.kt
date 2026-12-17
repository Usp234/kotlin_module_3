package com.example.kotlinmodule3.todo.domain.usecase

import com.example.kotlinmodule3.todo.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}
