package com.example.arquitectura.data.repository

import com.example.arquitectura.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskRepository {
    private val _tasks = MutableStateFlow(
        listOf(
            Task(id = "1", titulo = "Comprar pan", isCompleted = false),
            Task(id = "2", titulo = "Estudiar Compose", isCompleted = true),
            Task(id = "3", titulo = "Hacer ejercicio", isCompleted = false)
        )
    )

    fun getTasks(): Flow<List<Task>> {
        return _tasks.asStateFlow()
    }

    suspend fun updateTaskCompletion(taskId: String, isCompleted: Boolean) {
        val currentList = _tasks.value
        val updatedList = currentList.map { task ->
            if (task.id == taskId) {
                task.copy(isCompleted = isCompleted)
            } else {
                task
            }
        }
        _tasks.value = updatedList
    }

}