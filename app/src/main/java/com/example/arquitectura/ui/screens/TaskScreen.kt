package com.example.arquitectura.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.arquitectura.domain.model.Task
import com.example.arquitectura.ui.TaskViewModel

@Composable
fun TaskScreen(viewModel: TaskViewModel = viewModel(), modifier: Modifier = Modifier) {
    // 1. Observar el estado de la lista de tareas
    val tasks by viewModel.tasks.collectAsState()

    TaskList(
        tasks = tasks,
        // 2. Pasar el evento (callback) al ViewModel
        onToggleTask = viewModel::onTaskToggled,
        modifier = modifier
    )
}

@Composable
fun TaskList(tasks: List<Task>, onToggleTask: (Task) -> Unit, modifier: Modifier) {
    LazyColumn(modifier = modifier) {
        items(tasks) { task ->
            TaskItem(
                task = task,
                onClick = { onToggleTask(task) } // Envía el evento al ViewModel
            )
        }
    }
}

@Composable
fun TaskItem(task: Task, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick), // El click es el evento de actualización
            verticalAlignment = Alignment.CenterVertically
    ) {
        // Muestra si la tarea está completada con un Checkbox
        Checkbox(checked = task.isCompleted, onCheckedChange = { onClick() }, modifier = Modifier.padding(end = 8.dp))
        Text(
            text = task.titulo,
            style = if (task.isCompleted) TextStyle(textDecoration = TextDecoration.LineThrough) else TextStyle.Default
        )
    }
}