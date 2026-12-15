package com.example.prac2_1.presentation.navigation

import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.prac2_1.presentation.ui.screen.TodoDetailsScreen
import com.example.prac2_1.presentation.ui.screen.TodoListScreen
import com.example.prac2_1.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavigation(
    viewModel: TodoViewModel,
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {
    NavHost(navController, startDestination = "todos",
        modifier = modifier) {
        composable("todos") {
            TodoListScreen(viewModel) {todoId ->
                navController.navigate("details/$todoId")
            }
        }

        composable("details/{todoId}",
            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.IntType
                }
            )) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: -1

            TodoDetailsScreen(viewModel, todoId) {
                navController.popBackStack()
            }
        }
    }
}