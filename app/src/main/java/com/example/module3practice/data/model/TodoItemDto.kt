package com.example.module3practice.data.model

import com.example.module3practice.domain.model.TodoItem

data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
) {
    fun toDomain() = TodoItem(id, title, description, isCompleted)
}
