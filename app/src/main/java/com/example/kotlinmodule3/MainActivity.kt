package com.example.kotlinmodule3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.kotlinmodule3.practice04.CounterViewModel
import com.example.kotlinmodule3.practice05.ModuleNavHost
import com.example.kotlinmodule3.todo.data.local.TodoJsonDataSource
import com.example.kotlinmodule3.todo.data.repository.LocalTodoRepository
import com.example.kotlinmodule3.todo.domain.usecase.GetTodosUseCase
import com.example.kotlinmodule3.todo.domain.usecase.ToggleTodoUseCase
import com.example.kotlinmodule3.todo.presentation.viewmodel.TodoViewModel
import com.example.kotlinmodule3.ui.theme.KotlinModule3Theme

// Задание 3. События жизненного цикла в Logcat.
class MainActivity : ComponentActivity() {
    private val counterViewModel by viewModels<CounterViewModel>()
    private val todoViewModel by viewModels<TodoViewModel> {
        viewModelFactory {
            initializer {
                val source = TodoJsonDataSource(applicationContext.assets)
                val repository = LocalTodoRepository(source::readTodos)
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            val widthClass = calculateWindowSizeClass(this).widthSizeClass
            KotlinModule3Theme {
                ModuleNavHost(widthClass, counterViewModel, todoViewModel)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    private companion object {
        const val TAG = "Module3Lifecycle"
    }
}
