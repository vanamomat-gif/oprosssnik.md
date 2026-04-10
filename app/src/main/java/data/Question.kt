package com.example.oprosssmd.data

enum class QuestionType {
    TEXT,
    SINGLE_CHOICE,
    MULTIPLE_CHOICE
}

data class Question(
    val id: Int,
    val text: String,
    val type: QuestionType,
    val options: List<String>
)