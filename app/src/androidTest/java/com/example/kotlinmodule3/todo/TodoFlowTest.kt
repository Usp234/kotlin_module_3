package com.example.kotlinmodule3.todo

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.kotlinmodule3.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoFlowTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun showsAllThreeTasksFromJson() {
        openTodoList()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
        compose.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
        compose.onNodeWithText("Выполнено 1 из 3").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesStatus() {
        openTodoList()
        val checkbox = compose.onNodeWithContentDescription("Статус задачи «Купить молоко»")
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
        compose.onNodeWithText("Выполнено 2 из 3").assertIsDisplayed()
        checkbox.performClick()
        checkbox.assertIsOff()
        compose.onNodeWithText("Выполнено 1 из 3").assertIsDisplayed()
    }

    @Test
    fun navigatesFromListToDetailsAndBack() {
        openTodoList()
        compose.onNodeWithText("Позвонить маме").performClick()
        compose.onNodeWithText("Детали задачи").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
        compose.onNodeWithText("Спросить про выходные").assertIsDisplayed()
        compose.onNodeWithText("Статус: выполнено").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Выполнено 1 из 3").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }

    private fun openTodoList() {
        compose.onNodeWithText("TodoList").performClick()
        compose.waitUntil(5_000) {
            compose.onAllNodes(hasText("Купить молоко")).fetchSemanticsNodes().isNotEmpty()
        }
    }
}
