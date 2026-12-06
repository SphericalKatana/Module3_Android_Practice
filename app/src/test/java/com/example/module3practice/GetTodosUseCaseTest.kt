package com.example.module3practice

import com.example.module3practice.domain.model.TodoItem
import com.example.module3practice.domain.repository.TodoRepository
import com.example.module3practice.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetTodosUseCaseTest {
    @Test
    fun getTodos_returnsThreeTasks() = runBlocking {
        val repository = FakeTodoRepository()
        val result = GetTodosUseCase(repository)()
        assertEquals(3, result.size)
    }
}

internal class FakeTodoRepository : TodoRepository {
    private val todos = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ", "Android", false)
    )

    override suspend fun getTodos(): List<TodoItem> = todos.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index >= 0) todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
    }
}
