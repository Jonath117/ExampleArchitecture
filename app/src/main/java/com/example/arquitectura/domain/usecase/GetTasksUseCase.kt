package com.example.arquitectura.domain.usecase

import com.example.arquitectura.data.repository.TaskRepository
import com.example.arquitectura.domain.model.Task
import kotlinx.coroutines.flow.Flow

class GetTasksUseCase(private val repository: TaskRepository){

    // Retorna un Flow para que el ViewModel observe los cambios en tiempo real
    operator fun invoke(): Flow<List<Task>> {
        return repository.getTasks()
    }
}