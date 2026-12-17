package com.example.kotlinmodule3.todo.data.local

import android.content.res.AssetManager
import com.example.kotlinmodule3.todo.data.model.TodoItemDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

internal class TodoJsonDataSource(private val assets: AssetManager) {
    suspend fun readTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        val text = assets.open("todos.json").bufferedReader().use { it.readText() }
        val array = JSONArray(text)
        List(array.length()) { index ->
            val item = array.getJSONObject(index)
            TodoItemDto(
                id = item.getInt("id"),
                title = item.getString("title"),
                description = item.getString("description"),
                isCompleted = item.getBoolean("isCompleted"),
            )
        }
    }
}
