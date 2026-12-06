package com.example.module3practice

import com.example.module3practice.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class ToggleTodoUseCaseTest {
    @Test
    fun toggleTodo_changesIsCompleted() = runBlocking {
        val repository = FakeTodoRepository()
        val useCase = ToggleTodoUseCase(repository)

        useCase(1)
        assertTrue(repository.getTodos().first { it.id == 1 }.isCompleted)

        useCase(1)
        assertFalse(repository.getTodos().first { it.id == 1 }.isCompleted)
    }
}
