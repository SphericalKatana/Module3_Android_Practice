package com.example.module3practice.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.module3practice.data.local.TodoJsonDataSource
import com.example.module3practice.data.repository.TodoRepositoryImpl
import com.example.module3practice.domain.model.TodoItem
import com.example.module3practice.domain.usecase.GetTodosUseCase
import com.example.module3practice.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TodoUiState(
    val isLoading: Boolean = true,
    val todos: List<TodoItem> = emptyList(),
    val error: String? = null
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState = _uiState.asStateFlow()

    init { loadTodos() }

    fun loadTodos() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            runCatching { getTodos() }
                .onSuccess { _uiState.value = TodoUiState(isLoading = false, todos = it) }
                .onFailure {
                    _uiState.value = TodoUiState(
                        isLoading = false,
                        error = it.message ?: "Не удалось загрузить задачи"
                    )
                }
        }
    }

    fun onToggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            _uiState.value = _uiState.value.copy(todos = getTodos())
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory {
            val repository = TodoRepositoryImpl(TodoJsonDataSource(context))
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TodoViewModel(
                        GetTodosUseCase(repository),
                        ToggleTodoUseCase(repository)
                    ) as T
                }
            }
        }
    }
}
