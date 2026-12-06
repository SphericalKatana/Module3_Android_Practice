package com.example.module3practice.data.repository

import com.example.module3practice.data.local.TodoJsonDataSource
import com.example.module3practice.domain.model.TodoItem
import com.example.module3practice.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {
    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (cachedTodos == null) {
            cachedTodos = dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }
        return cachedTodos!!.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val current = cachedTodos ?: dataSource.getTodos()
            .map { it.toDomain() }.toMutableList()
        val index = current.indexOfFirst { it.id == id }
        if (index >= 0) {
            current[index] = current[index].copy(
                isCompleted = !current[index].isCompleted
            )
        }
        cachedTodos = current
    }
}
