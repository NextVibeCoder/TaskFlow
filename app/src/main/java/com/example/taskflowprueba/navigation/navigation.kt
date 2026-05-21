package com.example.taskflowprueba.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Main

@Serializable
data object SplashScreen


@Serializable
data class TaskDetail(var taskId: Int)
