package com.example.zd5_1_trembach.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.zd5_1_trembach.data.SpecialtyRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(id: Int, navController: NavHostController) {
    val context = LocalContext.current

    val specialty = SpecialtyRepository.specialty.find { it.id == id }
        ?: SpecialtyRepository.specialty.first()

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

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:+79024495815")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Phone, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Позвонить в приемную комиссию")
            }
        }
    }
}

@Preview(showBackground = true, name = "Экран деталей")
@Composable
fun DetailScreenPreview() {
    DetailScreen(id = 1, navController = rememberNavController())
}