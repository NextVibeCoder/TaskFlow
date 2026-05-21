package com.example.taskflowprueba.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.taskflowprueba.model.Priority
import com.example.taskflowprueba.model.Status
import com.example.taskflowprueba.model.Task
import com.example.taskflowprueba.repository.TaskRepository


class TaskViewModel : ViewModel() {


    var id by mutableStateOf("")
        private set

    private val repository = TaskRepository()

    var tasks by mutableStateOf(listOf<Task>())
        private set


    var title by mutableStateOf("")
        private set

    var priority by mutableStateOf(Priority.BAJO)
        private set

    var status by mutableStateOf(Status.PENDIENTE)
        private set

    var completed by mutableStateOf(false)
        private set

    var isEditing by mutableStateOf(false)
        private set

    fun clearForm() {
            id = ""
            title = ""
            priority = Priority.BAJO
            status = Status.PENDIENTE
            completed = false
            isEditing = false
        }
        
        private fun loadTasks() {
            tasks = repository.getTasks()
                .sortedByDescending { it.priority }
                .toList()
        }

        init{
            loadTasks()
        }

        fun onIdChange(newId: String) {
            id = newId
        }

        fun onTitleChange(newTitle: String) {
            title = newTitle
        }

        fun onPriorityChange(newPriority: Priority) {
            priority = newPriority
        }

        fun onStatusChange(newStatus: Status) {
            status = newStatus
        }

        fun onCompletedChange(newCompleted: Boolean) {
            completed = newCompleted
        }


        fun loadTask(taskId: Int?) {
            if (taskId == null) {
                clearForm()
                isEditing = false
                return
            }

            val task = repository.getTaskId(taskId)
            task?.let {
                id = it.id.toString()
                title = it.title
                priority = it.priority
                status = it.status
                completed = it.completed
                isEditing = true
            }
        }

        fun addTask() {
            if (id.isNotEmpty() && title.isNotEmpty()) {
                val task = Task(
                    id = id.toInt(),
                    title = title,
                    priority = priority,
                    status = status,
                    completed = completed
                )
                repository.addTask(task)
                loadTasks()
                clearForm()
            }
        }

        fun toggleTask(task: Task) {
            repository.toggleTask(task)
            loadTasks()
        }

        fun updateTask() {
            if (id.isNotEmpty() && title.isNotEmpty()) {
                val task = Task(
                    id = id.toInt(),
                    title = title,
                    priority = priority,
                    status = status,
                    completed = completed
                )
                repository.updateTask(task)
                loadTasks()
                clearForm()
                isEditing = false
            }
        }

        fun removeTask(task: Task) {
            repository.removeTask(task)
            loadTasks()
        }



        
    }


        
