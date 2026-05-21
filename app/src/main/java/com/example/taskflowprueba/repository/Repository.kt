package com.example.taskflowprueba.repository

import com.example.taskflowprueba.model.Priority
import com.example.taskflowprueba.model.Status
import com.example.taskflowprueba.model.Task


class TaskRepository {
    private val tasks = mutableListOf<Task>(
        Task(1, "Practicar java(mejor leguage)", true, Status.PENDIENTE, Priority.BAJO),
        Task(2, "Estudiar POO2", false, Status.EN_PROGRESO, Priority.MEDIO),
        Task(3, "Base de datos", false, Status.COMPLETADA, Priority.ALTO),
    )

    fun getTasks(): List<Task>  = tasks

    fun addTask(task: Task) = tasks.add(task)

    fun getTaskId(id: Int): Task? = tasks.find { it.id == id }

    fun removeTask(task: Task) = tasks.remove(task)

    fun updateTask(updatedTask: Task) {
        val index = tasks.indexOfFirst { it.id == updatedTask.id }
        if (index != -1) {
            tasks[index] = updatedTask
        }
    }

    fun toggleTask(task: Task) {
        val index = tasks.indexOf(task)
        if (index != -1) {
            tasks[index] = task.copy(completed = !task.completed)
        }
    }
}