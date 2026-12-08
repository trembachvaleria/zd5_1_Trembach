package com.example.zd5_1_trembach.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.zd5_1_trembach.data.Specialty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController) {

    var isDark by rememberSaveable { mutableStateOf(false) }

    val specialties = listOf(
        Specialty(1, "Программист", "Разработка ПО и мобильных приложений.", "09.02.07", "3 года 10 мес.", "Программист"),
        Specialty(2, "Системный администратор", "Обслуживание рабочих сетей.", "09.02.06", "3 года 10 мес.", "Сисадмин"),
        Specialty(3, "Веб-разработчик", "Создание сайтов и веб-приложений.", "09.02.07", "3 года 10 мес.", "Веб-разработчик")
    )

    MaterialTheme(
        colorScheme = if (isDark) darkColorScheme() else lightColorScheme()
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("ИТ-специальности") },
                    actions = {
                        IconButton(onClick = { isDark = !isDark }) {
                            Icon(
                                imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                                contentDescription = "Сменить тему"
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    Text(
                        text = "Выберите специальность",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier.padding(paddingValues).fillMaxSize()
            ) {
                items(specialties) { spec ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {
                                navController.navigate("detail/${spec.id}")
                            },
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = spec.title, style = MaterialTheme.typography.titleLarge)
                            Text(text = "Код: ${spec.code}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}