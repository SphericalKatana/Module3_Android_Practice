package com.example.module3practice

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.module3practice.domain.model.TodoItem
import com.example.module3practice.domain.repository.TodoRepository
import com.example.module3practice.domain.usecase.GetTodosUseCase
import com.example.module3practice.domain.usecase.ToggleTodoUseCase
import com.example.module3practice.presentation.screen.TodoListScreen
import com.example.module3practice.presentation.viewmodel.TodoViewModel
import com.example.module3practice.ui.theme.Module3Theme
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoListUiTest {
    @get:Rule val composeRule = createComposeRule()

    private fun viewModel(): TodoViewModel {
        val repo = object : TodoRepository {
            private val data = mutableListOf(
                TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
                TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
                TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
            )
            override suspend fun getTodos() = data.toList()
            override suspend fun toggleTodo(id: Int) {
                val i = data.indexOfFirst { it.id == id }
                if (i >= 0) data[i] = data[i].copy(isCompleted = !data[i].isCompleted)
            }
        }
        return TodoViewModel(GetTodosUseCase(repo), ToggleTodoUseCase(repo))
    }

    @Test
    fun allThreeTasksAreDisplayed() {
        composeRule.setContent {
            Module3Theme { TodoListScreen(viewModel(), onOpenTodo = {}) }
        }
        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxCanBeClicked() {
        composeRule.setContent {
            Module3Theme { TodoListScreen(viewModel(), onOpenTodo = {}) }
        }
        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
    }
}
