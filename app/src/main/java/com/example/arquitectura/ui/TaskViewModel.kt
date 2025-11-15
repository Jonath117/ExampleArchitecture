package com.example.arquitectura.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arquitectura.domain.model.Task
import com.example.arquitectura.domain.usecase.GetTasksUseCase
import com.example.arquitectura.domain.usecase.ToggleTaskCompletionUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class TaskViewModel (private val getTasksUseCase: GetTasksUseCase,
                     private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase
): ViewModel() {

    // Estado para la UI (observado por el Composable)
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        // Usa el Caso de Uso de Carga de Datos y lo recolecta
        viewModelScope.launch {
            getTasksUseCase()
                .collect { taskList ->
                    _tasks.value = taskList // Actualiza el estado
                }
        }
    }

    fun onTaskToggled(task: Task){
        viewModelScope.launch {
            toggleTaskCompletionUseCase(task)
        }
    }
}