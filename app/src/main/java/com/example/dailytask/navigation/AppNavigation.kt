package com.example.dailytask.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dailytask.screen.AddTaskScreen
import com.example.dailytask.screen.HomeScreen
import com.example.dailytask.screen.SplashScreen
import com.example.dailytask.viewmodel.TaskViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val viewModel: TaskViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {

            SplashScreen(navController)
        }

        composable("home") {

            HomeScreen(
                navController,
                viewModel
            )
        }

        composable("add") {

            AddTaskScreen(
                navController,
                viewModel
            )
        }
    }
}