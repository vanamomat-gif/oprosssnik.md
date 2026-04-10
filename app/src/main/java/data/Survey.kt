package com.example.oprosssmd.data

data class Survey(
    val id: Int,
    val title: String,
    val description: String,
    val questions: List<Question>
)