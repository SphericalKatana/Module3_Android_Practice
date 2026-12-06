package com.example.module3practice.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.module3practice.presentation.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onOpenTodo: (Int) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    Scaffold(topBar = { TopAppBar(title = { Text("TodoList") }) }) { padding ->
        when {
            state.isLoading -> CircularProgressIndicator(Modifier.padding(padding))
            state.error != null -> Text(state.error ?: "Ошибка", Modifier.padding(padding))
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).testTag("todo_list"),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.todos, key = { it.id }) { todo ->
                    Card(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.fillMaxWidth().padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                Modifier.weight(1f).clickable { onOpenTodo(todo.id) }
                            ) {
                                Text(todo.title, style = MaterialTheme.typography.titleMedium)
                                Text(todo.description, style = MaterialTheme.typography.bodyMedium)
                            }
                            Checkbox(
                                checked = todo.isCompleted,
                                onCheckedChange = { viewModel.onToggle(todo.id) },
                                modifier = Modifier.testTag("todo_checkbox_${todo.id}")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TodoDetailScreen(
    todoViewModel: TodoViewModel,
    todoId: Int,
    onBack: () -> Unit
) {
    val state by todoViewModel.uiState.collectAsState()
    val todo = state.todos.firstOrNull { it.id == todoId }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Детали задачи", style = MaterialTheme.typography.headlineMedium)
        if (todo == null) {
            Text("Задача не найдена или ещё загружается")
        } else {
            Text(todo.title, style = MaterialTheme.typography.titleLarge)
            Text(todo.description)
            Text(if (todo.isCompleted) "Статус: выполнена" else "Статус: не выполнена")
        }
        Button(onClick = onBack) { Text("Назад") }
    }
}
