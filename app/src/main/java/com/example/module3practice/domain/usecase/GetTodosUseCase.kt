package com.example.module3practice.domain.usecase

import com.example.module3practice.domain.model.TodoItem
import com.example.module3practice.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}
