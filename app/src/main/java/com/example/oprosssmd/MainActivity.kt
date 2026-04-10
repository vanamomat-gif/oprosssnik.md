package com.example.oprosssmd.ui.theme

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

    val surveys = remember { generateSurveys() }

    var customSurveys by remember { mutableStateOf(listOf<Survey>()) }

    val allSurveys = surveys + customSurveys

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // КНОПКА + НОВЫЙ ОПРОС
        Button(
            onClick = {
                val newSurvey = Survey(
                    id = allSurveys.size + 1,
                    title = "Новый опрос ${allSurveys.size + 1}",
                    description = "Создан вручную",
                    questions = emptyList()
                )
                customSurveys = customSurveys + newSurvey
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
            items(allSurveys) { survey ->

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



fun generateSurveys(): List<Survey> {

    val topics = listOf(
        "Привычки сна",
        "Учёба и продуктивность",
        "Социальные сети",
        "Питание",
        "Финансовые привычки",
        "Спорт и активность",
        "Стресс и настроение",
        "Игры и развлечения",
        "Будущее и цели",
        "Обучение программированию",
        "Отношения с друзьями",
        "Семейные отношения",
        "Хобби и интересы",
        "Работа и подработка",
        "Образ жизни",
        "Путешествия",
        "Финансовая грамотность",
        "Технологии и гаджеты",
        "Саморазвитие",
        "Мотивация и дисциплина"
    )

    return topics.mapIndexed { index, topic ->

        val questions = List(5) { i ->
            Question(
                id = i + 1,
                text = "Вопрос ${i + 1} ($topic)",
                type = QuestionType.TEXT,
                options = emptyList()
            )
        }

        Survey(
            id = index + 1,
            title = topic,
            description = "Опрос по теме: $topic",
            questions = questions
        )
    }
}