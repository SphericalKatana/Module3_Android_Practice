package com.example.module3practice.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import com.example.module3practice.R
import com.example.module3practice.presentation.viewmodel.CounterViewModel

data class PracticeCard(
    val imageResource: Int,
    val title: String,
    val description: String
)

private val sampleCards = listOf(
    PracticeCard(R.drawable.sample_image, "Карточка 1", "Описание первой карточки"),
    PracticeCard(R.drawable.sample_image, "Карточка 2", "Описание второй карточки"),
    PracticeCard(R.drawable.sample_image, "Карточка 3", "Описание третьей карточки"),
    PracticeCard(R.drawable.sample_image, "Карточка 4", "Описание четвёртой карточки"),
    PracticeCard(R.drawable.sample_image, "Карточка 5", "Описание пятой карточки"),
    PracticeCard(R.drawable.sample_image, "Карточка 6", "Описание шестой карточки")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListSampleScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("LazyColumn — список карточек") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(sampleCards) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(item.imageResource),
                            contentDescription = item.title,
                            modifier = Modifier.size(112.dp),
                            contentScale = ContentScale.Crop
                        )
                        Column(Modifier.padding(16.dp)) {
                            Text(item.title, style = MaterialTheme.typography.titleLarge)
                            Text(item.description, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CounterScreen(viewModel: CounterViewModel) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Счётчик", style = MaterialTheme.typography.headlineMedium)
        Text(viewModel.count.toString(), style = MaterialTheme.typography.displayLarge, modifier = Modifier.testTag("counter_value"))
        Button(onClick = viewModel::increment) { Text("Увеличить") }
    }
}

@Composable
fun HomeScreen(onDetails: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Главный экран (Home)", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onDetails) { Text("Открыть Details") }
    }
}

@Composable
fun DetailsScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Экран Details", style = MaterialTheme.typography.headlineMedium)
        Text("Это второй экран приложения.")
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Назад") }
    }
}

@Composable
fun AdaptiveScreen(windowSize: WindowWidthSizeClass) {
    val isWide = windowSize != WindowWidthSizeClass.Compact
    if (isWide) {
        Row(Modifier.fillMaxSize().padding(20.dp), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            Card(Modifier.weight(1f).fillMaxHeight()) {
                Text("Список слева", Modifier.padding(24.dp), style = MaterialTheme.typography.titleLarge)
            }
            Card(Modifier.weight(1f).fillMaxHeight()) {
                Text("Детали справа", Modifier.padding(24.dp), style = MaterialTheme.typography.titleLarge)
            }
        }
    } else {
        Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(Modifier.fillMaxWidth()) { Text("Список", Modifier.padding(24.dp)) }
            Card(Modifier.fillMaxWidth()) { Text("Детали", Modifier.padding(24.dp)) }
        }
    }
}
