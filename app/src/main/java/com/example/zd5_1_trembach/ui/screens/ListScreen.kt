package com.example.zd5_1_trembach.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.zd5_1_trembach.data.SpecialtyRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(navController: NavHostController, isDark: Boolean, onThemeChange: () -> Unit) {
    val specialties = SpecialtyRepository.specialty

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ИТ-специальности") },
                actions = {
                    Icon(
                        imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = "Сменить тему",
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { onThemeChange() }
                    )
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
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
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

@Preview(showBackground = true, name = "Главный экран")
@Composable
fun ListScreenPreview() {
    ListScreen(
        navController = rememberNavController(),
        isDark = false,
        onThemeChange = {}
    )
}

