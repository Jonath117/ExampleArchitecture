package com.example.arquitectura.domain.model

data class Task (
    val id: String,
    val titulo: String,
    val isCompleted: Boolean = false
)

