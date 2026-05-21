package com.example.taskflowprueba.model



    enum class Status {
        PENDIENTE, EN_PROGRESO, COMPLETADA
    }

    enum class Priority {
        BAJO, MEDIO, ALTO
    }

    data class Task(
        val id: Int,
        val title: String,
        val completed: Boolean = false,
        val status: Status = Status.PENDIENTE,
        val priority: Priority = Priority.BAJO,

    )
