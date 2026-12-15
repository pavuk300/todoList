package com.example.prac2_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prac2_1.data.local.TodoJsonDataSource
import com.example.prac2_1.data.repository.TodoRepositoryImpl
import com.example.prac2_1.domain.usecase.GetTodosUseCase
import com.example.prac2_1.domain.usecase.ToggleTodoUseCase
import com.example.prac2_1.presentation.navigation.TodoNavigation
import com.example.prac2_1.presentation.viewmodel.TodoViewModel
import com.example.prac2_1.presentation.viewmodel.TodoViewModelFactory
import com.example.prac2_1.ui.theme.Prac2_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val todoJsonDataSource = TodoJsonDataSource(this)
        val todoRepositoryImpl = TodoRepositoryImpl(todoJsonDataSource)
        val getTodosUseCase = GetTodosUseCase(todoRepositoryImpl)
        val toggleTodoUseCase = ToggleTodoUseCase(todoRepositoryImpl)
        val todoViewModelFactory = TodoViewModelFactory(getTodosUseCase, toggleTodoUseCase)


        setContent {
            Prac2_1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val todoViewModel: TodoViewModel = viewModel(factory = todoViewModelFactory)
                    TodoNavigation(
                        todoViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}