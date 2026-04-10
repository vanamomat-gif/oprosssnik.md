package com.example.oprosssmd.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SurveyDetailScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Экран опроса",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Здесь будут вопросы и ответы")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            // позже добавим возврат назад
        }) {
            Text("Завершить")
        }
    }
}