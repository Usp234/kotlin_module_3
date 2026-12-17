package com.example.kotlinmodule3.todo.data.repository

import com.example.kotlinmodule3.todo.data.model.TodoItemDto
import com.example.kotlinmodule3.todo.domain.model.TodoItem
import com.example.kotlinmodule3.todo.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal class LocalTodoRepository(
    private val loadTodos: suspend () -> List<TodoItemDto>,
) : TodoRepository {
    private val mutex = Mutex()
    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock { loadIfNeeded() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            todos = loadIfNeeded().map { item ->
                if (item.id == id) item.copy(isCompleted = !item.isCompleted) else item
            }
        }
    }

    private suspend fun loadIfNeeded(): List<TodoItem> =
        todos ?: loadTodos().map(TodoItemDto::toDomain).also { todos = it }
}
