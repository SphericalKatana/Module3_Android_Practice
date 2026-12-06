
package com.example.module3practice.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.module3practice.presentation.screen.*
import com.example.module3practice.presentation.viewmodel.CounterViewModel
import com.example.module3practice.presentation.viewmodel.TodoViewModel

@Composable
fun PracticeApp(
    windowSize: WindowWidthSizeClass,
    counterViewModel: CounterViewModel,
    todoViewModel: TodoViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {
        composable("menu") {
            PracticeMenu(
                onOpen = { navController.navigate(it) }
            )
        }

        composable("list") {
            ListSampleScreen()
        }

        composable("lifecycle") {
            LifecycleScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("counter") {
            CounterScreen(counterViewModel)
        }

        composable("home") {
            HomeScreen(
                onDetails = { navController.navigate("details") }
            )
        }

        composable("details") {
            DetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable("adaptive") {
            AdaptiveScreen(windowSize)
        }

        composable("todos") {
            TodoListScreen(
                todoViewModel,
                onOpenTodo = { id ->
                    navController.navigate("todo/$id")
                }
            )
        }

        composable(
            route = "todo/{todoId}",
            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            TodoDetailScreen(
                todoViewModel = todoViewModel,
                todoId = entry.arguments?.getInt("todoId") ?: -1,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

@Composable
private fun PracticeMenu(onOpen: (String) -> Unit) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Практические задания — модуль 3",
                style = MaterialTheme.typography.headlineSmall
            )

            Text("Выбери задание для демонстрации.")

            listOf(
                "Задание 1–2: LazyColumn и тема" to "list",
                "Задание 3: жизненный цикл Activity" to "lifecycle",
                "Задание 4: ViewModel и счётчик" to "counter",
                "Задание 5: навигация" to "home",
                "Задание 6: адаптивный интерфейс" to "adaptive",
                "Задание 7: TodoList" to "todos"
            ).forEach { (label, route) ->
                Button(
                    onClick = { onOpen(route) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(label)
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LifecycleScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Жизненный цикл Activity") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Жизненный цикл Activity",
                style = MaterialTheme.typography.headlineSmall
            )

            Text("Activity проходит несколько этапов своего жизненного цикла:")

            Text("1. onCreate() — создание Activity.")
            Text("2. onStart() — Activity становится видимой.")
            Text("3. onResume() — Activity выходит на передний план.")
            Text("4. onPause() — Activity теряет фокус.")
            Text("5. onStop() — Activity перестаёт быть видимой.")
            Text("6. onDestroy() — Activity уничтожается.")

            HorizontalDivider()

            Text(
                "Как проверить:",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                "1. Открой Logcat в Android Studio.\n" +
                        "2. Введи в строку поиска Module3Lifecycle.\n" +
                        "3. Сверни приложение и вернись в него.\n" +
                        "4. Посмотри, какие события появились в журнале."
            )

            Text(
                "События записываются через Log.d() в MainActivity."
            )
        }
    }
}
