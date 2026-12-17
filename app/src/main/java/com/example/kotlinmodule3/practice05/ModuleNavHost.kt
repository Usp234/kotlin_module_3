package com.example.kotlinmodule3.practice05

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kotlinmodule3.practice04.CounterViewModel
import com.example.kotlinmodule3.practice06.AdaptiveHomeScreen
import com.example.kotlinmodule3.todo.presentation.ui.screen.TodoDetailScreen
import com.example.kotlinmodule3.todo.presentation.ui.screen.TodoListScreen
import com.example.kotlinmodule3.todo.presentation.viewmodel.TodoViewModel

private const val HOME = "home"
private const val DETAILS = "details"
private const val TODO_LIST = "todo"
private const val TODO_DETAIL = "todo/{id}"

@Composable
fun ModuleNavHost(
    widthClass: WindowWidthSizeClass,
    counter: CounterViewModel,
    todo: TodoViewModel,
) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = HOME) {
        composable(HOME) {
            val count by counter.count.collectAsState()
            ModuleScreen("Модуль 3") { modifier ->
                AdaptiveHomeScreen(
                    widthClass = widthClass,
                    count = count,
                    onIncrement = counter::increment,
                    onDetails = { navController.navigate(DETAILS) },
                    onTodo = { navController.navigate(TODO_LIST) },
                    modifier = modifier,
                )
            }
        }
        composable(DETAILS) {
            ModuleScreen("Details") { modifier ->
                DetailsScreen(onBack = { navController.popBackStack() }, modifier = modifier)
            }
        }
        composable(TODO_LIST) {
            val state by todo.state.collectAsState()
            ModuleScreen("TodoList", onBack = { navController.popBackStack() }) { modifier ->
                TodoListScreen(
                    state = state,
                    onOpen = { id -> navController.navigate("todo/$id") },
                    onToggle = todo::toggle,
                    modifier = modifier,
                )
            }
        }
        composable(TODO_DETAIL, arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
            val state by todo.state.collectAsState()
            val id = requireNotNull(entry.arguments).getInt("id")
            ModuleScreen("Детали задачи") { modifier ->
                TodoDetailScreen(
                    id = id,
                    state = state,
                    onBack = { navController.popBackStack() },
                    modifier = modifier,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ModuleScreen(
    title: String,
    onBack: (() -> Unit)? = null,
    content: @Composable (Modifier) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) {
                        TextButton(onClick = onBack) { Text("Назад") }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            )
        },
        content = { insets -> content(Modifier.fillMaxSize().padding(insets)) },
    )
}

@Composable
private fun DetailsScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text("Навигация в Compose", style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "Вы открыли экран Details по маршруту details. Кнопка «Назад» возвращает на Home.",
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
        item { Button(onClick = onBack) { Text("Назад") } }
    }
}
