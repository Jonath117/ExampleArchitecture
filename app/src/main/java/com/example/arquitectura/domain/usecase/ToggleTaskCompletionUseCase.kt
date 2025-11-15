package com.example.arquitectura.domain.usecase

import com.example.arquitectura.data.repository.TaskRepository
import com.example.arquitectura.domain.model.Task


class ToggleTaskCompletionUseCase(private val repository: TaskRepository){
    // Función suspend para operaciones que bloquean (ej. DB IO)

    suspend operator fun invoke(task: Task){
        val newStatus = !task.isCompleted
        repository.updateTaskCompletion(task.id, newStatus)
    }
}