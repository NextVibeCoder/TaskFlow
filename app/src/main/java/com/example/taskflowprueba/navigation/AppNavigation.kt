package com.example.taskflowprueba.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.taskflowprueba.screen.MainScreen
import com.example.taskflowprueba.screen.SplashScreen as SplashScreenComposable
import com.example.taskflowprueba.screen.TaskDetailScreen
import com.example.taskflowprueba.viewmodel.TaskViewModel

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val viewModel: TaskViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = SplashScreen,
        modifier = modifier
    ) {


        composable<SplashScreen> {
            SplashScreenComposable(
                onSplashFinished = {
                    navController.navigate(Main) {
                        popUpTo(SplashScreen) { inclusive = true }
                    }
                }
            )
        }

        composable<Main> {
            MainScreen(
                viewModel = viewModel,
                onNavigateToDetail = { taskId ->
                    navController.navigate(TaskDetail(taskId))
                }
            )
        }

        composable<TaskDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<TaskDetail>()
            TaskDetailScreen(
                taskId = route.taskId,
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
