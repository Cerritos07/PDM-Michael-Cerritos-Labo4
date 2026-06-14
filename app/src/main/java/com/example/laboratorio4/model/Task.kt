package com.example.laboratorio4.model

data class Task(
    val id: Int = 0,
    val title: String,
    val description: String,
    val endDate: String,
    val isCompleted: Boolean = false
)
