package com.example.kotlinmodule3.todo.domain.repository

import com.example.kotlinmodule3.todo.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
