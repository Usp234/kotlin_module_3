package com.example.kotlinmodule3.todo

import com.example.kotlinmodule3.todo.data.model.TodoItemDto
import com.example.kotlinmodule3.todo.data.repository.LocalTodoRepository
import com.example.kotlinmodule3.todo.domain.usecase.GetTodosUseCase
import com.example.kotlinmodule3.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class TodoUseCasesTest {
    private val repository = LocalTodoRepository {
        listOf(
            TodoItemDto(1, "Первая задача", "Описание первой задачи", false),
            TodoItemDto(2, "Вторая задача", "Описание второй задачи", true),
            TodoItemDto(3, "Третья задача", "Описание третьей задачи", false),
        )
    }

    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(listOf(1, 2, 3), getTodos().map { it.id })
    }

    @Test
    fun toggleTodoChangesOnlySelectedTask() = runBlocking {
        val before = getTodos()
        toggleTodo(1)
        assertEquals(listOf(before.first().copy(isCompleted = true)) + before.drop(1), getTodos())

        toggleTodo(1)
        assertEquals(before, getTodos())
    }
}
