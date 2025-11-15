package com.example.arquitectura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.arquitectura.data.repository.TaskRepository
import com.example.arquitectura.domain.usecase.GetTasksUseCase
import com.example.arquitectura.domain.usecase.ToggleTaskCompletionUseCase
import com.example.arquitectura.ui.TaskViewModel
import com.example.arquitectura.ui.screens.TaskScreen
import com.example.arquitectura.ui.theme.ArquitecturaTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class TaskViewModelFactory(
    private val getTasksUC: GetTasksUseCase,
    private val toggleTaskUC: ToggleTaskCompletionUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(getTasksUC, toggleTaskUC) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class MainActivity : ComponentActivity() {

    // Instancia de dependencias
    private val taskRepository = TaskRepository()
    private val getTasksUseCase = GetTasksUseCase(taskRepository)
    private val toggleTaskCompletionUseCase = ToggleTaskCompletionUseCase(taskRepository)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArquitecturaTheme {
                Scaffold (modifier = Modifier.fillMaxSize()) { it ->

                    TaskScreenWithViewModel(
                        factory = remember {
                            TaskViewModelFactory(getTasksUseCase, toggleTaskCompletionUseCase)
                        },
                        modifier = Modifier.padding(it)
                    )
                }
            }
        }
    }
}

// Wrapper para inyectar el ViewModel usando el Factory
@Composable
fun TaskScreenWithViewModel(
    factory: ViewModelProvider.Factory,
    modifier: Modifier = Modifier
) {
    // Usar la sobrecarga de viewModel que acepta un factory
    val viewModel: TaskViewModel = viewModel(factory = factory)
    TaskScreen(viewModel = viewModel, modifier = modifier)
}