package com.example.kotlinmodule3.todo.data.model

import com.example.kotlinmodule3.todo.domain.model.TodoItem

internal data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
) {
    fun toDomain() = TodoItem(id, title, description, isCompleted)
}
