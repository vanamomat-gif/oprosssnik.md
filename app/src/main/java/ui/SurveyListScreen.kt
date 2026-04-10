package com.example.oprosssmd.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.oprosssmd.data.Question
import com.example.oprosssmd.data.QuestionType
import com.example.oprosssmd.data.Survey

@Composable
fun SurveyListScreen() {

    var surveys by remember { mutableStateOf(generateSurveys()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔘 КНОПКА НОВЫЙ ОПРОС
        Button(
            onClick = {
                val newSurvey = Survey(
                    id = surveys.size + 1,
                    title = "Новый опрос ${surveys.size + 1}",
                    description = "Создан вручную",
                    questions = emptyList()
                )
                surveys = surveys + newSurvey
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Новый опрос")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Список опросов",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(surveys) { survey ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {

                        Text(text = survey.title)
                        Text(text = survey.description)
                        Text(text = "Вопросов: ${survey.questions.size}")
                    }
                }
            }
        }
    }
}

