package com.example.kotlinmodule3.todo.domain.usecase

import com.example.kotlinmodule3.todo.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke() = repository.getTodos()
}
