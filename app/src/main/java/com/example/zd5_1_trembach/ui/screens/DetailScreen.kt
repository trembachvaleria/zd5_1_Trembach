package com.example.zd5_1_trembach.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.zd5_1_trembach.data.Specialty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(id: Int, navController: NavHostController) {
    val specialty = when (id) {
        1 -> Specialty(1, "Программист", "Разработка ПО и мобильных приложений.", "09.02.07", "3 года 10 мес.", "Программист")
        2 -> Specialty(2, "Системный администратор", "Обслуживание рабочих сетей.", "09.02.06", "3 года 10 мес.", "Сисадмин")
        3 -> Specialty(3, "Веб-разработчик", "Создание сайтов.", "09.02.07", "3 года 10 мес.", "Веб-разработчик")
        else -> Specialty(0, "Неизвестно", "Нет данных", "", "", "")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали специальности") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = specialty.title, style = MaterialTheme.typography.headlineMedium)
            Text(text = "Специальность: ${specialty.code}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Срок обучения: ${specialty.duration}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Квалификация: ${specialty.qualification}", style = MaterialTheme.typography.bodyLarge)
            Text(text = specialty.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}